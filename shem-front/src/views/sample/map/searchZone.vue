<template>
    <div>
        <div id="map"></div>
        <div class="button-group">
            <input type="range" class="prog" v-show="draw.cntrPos!==null" v-model="draw.dist" min="50" max="2000" style="width: 100%; background-color: #434343;"/>
            <div v-show="draw.cntrPos!==null">{{draw.dist}}m</div>
        </div>
        <div class="button-group">
            <button @click="setZoneStart">설정시작</button>
            <button @click="setZoneEnd">설정종료</button>
            <button v-show="selectedMarker!=null" v-on:click="removeMarker">마커삭제</button>
        </div>
    </div>
</template>

<script>

import mapMixins from '@/views/common/mixins/mapMixins.vue'

export default {
    name: "zoneMap",
    mixins: [mapMixins],
    data() {
        return {
            markerPositions1: [
                [33.452278, 126.567803],
                [33.452671, 126.574792],
                [33.451744, 126.572441],
            ],
            markerPositions2: [
                [37.499590490909185, 127.0263723554437],
                [37.499427948430814, 127.02794423197847],
                [37.498553760499505, 127.02882598822454],
                [37.497625593121384, 127.02935713582038],
                [37.49629291770947, 127.02587362608637],
                [37.49754540521486, 127.02546694890695],
                [37.49646391248451, 127.02675574250912],
            ],
        }
    },
    methods: {
        init: function() {

        },
        setZoneStart: function() {
            let $this = this;
            $this.setStart();
        },
        setZoneEnd: function() {
            let $this = this;
            $this.setEnd();
        },
        removeMarker: function() {
            let $this = this;
            $this.deleteMarker();
        }
    },
    mounted: function() {
        let $this = this;
        $this.initMap();
    }
}
</script>

<style scoped>
#map {
  width: 100%;
  height: 400px;
}

.button-group {
  margin: 10px 0px;
}

button {
  margin: 0 3px;
}
.node {
    position: absolute;
    background-image: url(https://t1.daumcdn.net/localimg/localimages/07/mapapidoc/sign-info-64.png);
    cursor: pointer;
    width: 64px;
    height: 64px;
}

.tooltip {
    background-color: #fff;
    position: absolute;
    border: 2px solid #333;
    font-size: 25px;
    font-weight: bold;
    padding: 3px 5px 0;
    left: 65px;
    top: 14px;
    border-radius: 5px;
    white-space: nowrap;
    display: none;
}

.tracker {
    position: absolute;
    margin: -35px 0 0 -30px;
    display: none;
    cursor: pointer;
    z-index: 3;
}

.icon {
    position: absolute;
    left: 6px;
    top: 9px;
    width: 48px;
    height: 48px;
    background-image: url(https://t1.daumcdn.net/localimg/localimages/07/mapapidoc/sign-info-48.png);
}

.balloon {
    position: absolute;
    width: 60px;
    height: 60px;
    background-image: url(https://t1.daumcdn.net/localimg/localimages/07/mapapidoc/balloon.png);
    -ms-transform-origin: 50% 34px;
    -webkit-transform-origin: 50% 34px;
    transform-origin: 50% 34px;
}
</style>
