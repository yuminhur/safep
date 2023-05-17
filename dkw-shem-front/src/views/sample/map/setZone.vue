<template>
    <div class="row">
        <div id="map"></div>
    </div>
    <div class="row">
        <div class="col-12 mb-4">
            <input type="range" class="prog" v-show="draw.cntrPos!==null" v-model="draw.dist" min="50" max="2000" style="width: 100%; background-color: #434343;"/>
            <div v-show="draw.cntrPos!==null">{{draw.dist}}m</div>
        </div>
    </div>
    <div class="row">
        <div class="mb-4">
            <p>{{draw.pstno}}</p>
            <p>{{draw.addrBase}} {{draw.addrSpec}}</p>
        </div>
    </div>
    <div class="row">

        <button @click="setZoneStart">설정시작</button>
        <button @click="setZoneEnd">설정종료</button>
        <button v-show="selectedMarker!=null" v-on:click="removeMarker">마커삭제</button>
    </div>
    
</template>

<script>

import mapMixins from '@/views/common/mixins/mapMixins.vue'

export default {
    name: "zoneMap",
    mixins: [mapMixins],
    data() {
        return {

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

<style>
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
