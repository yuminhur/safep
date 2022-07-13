<template>
    <div class="control">
        <button @click="zoom(-1)" class="zoom"><span class="material-icons">zoom_in</span></button>
        <button @click="zoom(1)"  class="zoom"><span class="material-icons">zoom_out</span></button>
    </div>
    <div class="map-area">
        <div class="harbors">
            <div class="harbor" :class="{ active : zone === activeZone }" v-for="zone in zoneList" :key="zone.seq" @click="showOnMap(zone)">
                <h4>{{ zone.place }}</h4>
            </div>
        </div>
    </div>
    <KakaoMap
        ref="kmap"
        :options="mapOption">
        <template v-slot:overlay>
            <div class="overlay-popup" ref="zoneOverlay">
                <div v-if="overlayZone">
                    <h3>{{overlayZone.place}}</h3>
                    <div class="addr">{{overlayZone.addr}}</div>
                    <a href="#" class="close" @click.prevent="closeOverlay"><span class="material-icons">close</span></a>
                </div>
            </div>        
        </template>
    </KakaoMap>
    <div>
        <input type="range" v-model="activeZone.valdRngeDist" min="5" max="200" style="width: 90%; background-color: #434343; margin-left: 10px;">
    </div>
</template>

<script>

import baseMixins    from '@/views/common/mixins/baseMixins.vue'
import KakaoMap      from '@/components/map/kakaoMap.vue'
import MarkerHandler from '@/components/map/marker-handler.js'
import Overlay       from '@/components/map/overlay.js'
import Rectangle     from '@/components/map/rectangle.js'

import api from '@/views/sample/map/api.js'

export default {
    mixins: [baseMixins],
    components: {
        KakaoMap
    },
    data: function() {
		return {
            mapOption: {
                center: {
                    latVal: 33.450701,
                    lonVal: 126.570667
                },
                level: 3
            },
            rectangleOption: {
                strokeWeight  : 1        , // 선의 두께입니다
                strokeColor   : '#00A0E9', // 선의 색깔입니다
                strokeOpacity : 0.1      , // 선의 불투명도 입니다 1에서 0 사이의 값이며 0에 가까울수록 투명합니다
                strokeStyle   : 'solid'  , // 선의 스타일입니다
                fillColor     : '#00A0E9', // 채우기 색깔입니다
                fillOpacity   : 0.2      , // 채우기 불투명도 입니다
            },
            zoneList: [],            // datalist
            markers: null,          // marker handler
            // activeHarbor: {dist: 5},     // seleted harbor
            overlay: null,          // overlay instance
            overlayZone: null,    // overlay에 보여줄 데이터
            activeZone: {
                flag         : false,
                locNo        : '',
                locNm        : '',
                latVal       : 0,
                lonVal       : 0,
                swstLatVal   : 0,
                nestLatVal   : 0,
                swstLonVal   : 0,
                nestLonVal   : 0,
                valdRngeDist : 10,
                pstno        : '',
                addrBase     : '',
                addrSpec     : '',
                cntrPos      : null,
                rectangle    : null,
                marker       : null,
                cstmOvrlay   : null,
            },
        }
    },
    methods: {
        zoom(delta) {
            const level = Math.max(3, this.mapOption.level + delta);
            this.mapOption.level = level;
        },
        showOnMap(zone) { 
            this.setMapInfo(zone);
            this.mapOption.center = {
                latVal: zone.latVal,
                lonVal: zone.lonVal
            }
        },
        closeOverlay() {
            this.overlay.hide();
        },
        setMapInfo(params) {
            console.log(params);
            if ( this.WebUtil.isNull(params.cntrPos) && this.WebUtil.isNotNull(params.latVal) && this.WebUtil.isNotNull(params.lonVal) ) {
                // params.cntrPos = this.getLatLng(params.latVal, params.lonVal);
            }

            this.activeZone = {
                flag         : false,
                locNo        : params.locNo,
                locNm        : params.locNm,
                latVal       : params.latVal,
                lonVal       : params.lonVal,
                swstLatVal   : params.swstLatVal,
                nestLatVal   : params.swstLonVal,
                swstLonVal   : params.nestLatVal,
                nestLonVal   : params.nestLonVal,
                valdRngeDist : params.valdRngeDist,
                pstno        : params.pstno,
                addrBase     : params.addrBase,
                addrSpec     : params.addrSpec,
                cntrPos      : params.cntrPos,
                rectangle    : params.rectangle,
                marker       : params.marker,
                cstmOvrlay   : params.cstmOvrlay,
            }
        }
    },
    mounted() {

        const map = this.$refs.kmap;

        this.markers = new MarkerHandler(map, {
            markerClicked: (zone) => {
                this.showOnMap(zone);
                this.overlayZone = zone;
                this.overlay.showAt(zone.latVal, zone.lonVal);
            }
        });

        this.rectangle = new Rectangle(map, this.rectangleOption);

        this.overlay = new Overlay(map, this.$refs.zoneOverlay);

        api.harbor.all(res => {
            console.log('[항구목록]', res.harbors);
            this.zoneList = res.harbors;

            // this.markers.add(this.harbors, (harbor) => {
            //     return {
            //         lat: harbor.lat,
            //         lng: harbor.lng
            //     }
            // });

            this.zoneList.forEach((zone) => {
                this.markers.add(zone);
                this.rectangle.add(zone);
            });
            
        });
    },
    watch: {
        'activeZone.valdRngeDist'(cur) {
            this.rectangle.changeBounds(this.activeZone, cur);
        }
    }
}
</script>

<style lang="scss" scoped>

.control {
    button {
        border: 1px solid transparent;
        padding: 6px;
        background-color: #efefefdd;
        border-radius: 6px;
        &:hover {
            background-color: #ddd;
            border-color: #ddd;
            cursor: pointer;
        }
        &:active {
            background-color: #aaa;
            border-color: #aaa;
        }
    }
}

.map-area {
    display: flex;
    .harbors {
        .harbor {
            padding: 10px;
            border: 1px solid transparent;
            &:hover {
                background-color: aliceblue;
                border-color: #6a9dff;
                cursor: pointer;
            }
            &:active {
                background-color: rgb(166, 197, 224);
                border-color: #4471c5;
            }
            &.active {
                background-color: rgb(253, 229, 150);
                border-color: rgb(211, 173, 3);
            }
            h4 {
                margin: 0;
            }
        }
    } 
}

.kmap {
    flex: 1 1 auto;

    .overlay-popup {
        background-color:#ffffffcc;
        box-shadow: 0 0 8px #0000004d, 0 0 1px 2px #00000022;
        max-width: 200px;
        min-width: 160px;
        position: absolute;
        bottom: 44px;
        left: 50%;
        transform: translateX(-50%);
        h3 {
            margin: 0;
            padding: 8px;
            padding-right: 24px;
            background-color: #ed4215;
            color: white;
            font-weight: 400;
            font-size: 16px;
        }
        .addr {
            padding: 8px;
            white-space: break-spaces;
        }
        .close {
            color: black;
            position: absolute;
            top: 0;
            left: 100%;
            transform: translate(-50%, -50%);
            background-color: white;
            border-radius: 100%;
            line-height: 0;
            padding: 6px;
            box-shadow: 0 0 6px #0000004d;
        }
    }
}

</style>

