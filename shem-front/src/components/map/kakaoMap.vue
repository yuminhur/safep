<template>
    <div ref="map" class="kmap" style="width: 100%; height: 300px;"></div>
    <slot name="overlay"></slot>
    
</template>

<script>

const kakao = window.kakao
export default {
    props: ['options'],
    emits: ['onChangeMapBounds', 'onClickedMap'],
    data() {
        return {
            mapInstance: null
        }
    },
    methods: {
        initMap: function() {

            const $this = this;
            const container = this.$refs.map;
            const { center, level } = this.options;

            // 지도 초기화
            this.mapInstance = new kakao.maps.Map(container, {
                center: new kakao.maps.LatLng(center.latVal, center.lonVal),
                level
            });

            kakao.maps.event.addListener(this.mapInstance, 'click', function(mouseEvent) {
                $this.$emit('onClickedMap', mouseEvent.latLng);
            });

            // 지도레벨이 변경되었거나 지도가 이동이 되었을 경우 발생하는 이벤트
            kakao.maps.event.addListener(this.mapInstance, 'idle', function() {
                // 지도레벨이 8정도이면 마커를 분간하기 어려움
                if ( $this.mapInstance.getLevel() < 8 )
                {
                    const bounds = $this.mapInstance.getBounds();
                    
                    const sw = bounds.getSouthWest();
                    const ne = bounds.getNorthEast();
                    const southLat = sw.getLat();
                    const westLng  = sw.getLng();
                    const northLat = ne.getLat();
                    const eastLng  = ne.getLng();
                    
                    const center  = $this.mapInstance.getCenter();
                    const cntrLat = center.getLat();                    
                    const cntrLng = center.getLng();


                    // $this.currLat = cntrLat;
                    // $this.currLng = cntrLng,
                    // $this.currSouthLat = southLat,
                    // $this.currNorthLat = northLat,
                    // $this.currWestLng  = westLng,
                    // $this.currEastLng  = eastLng,

                    // console.log($this.currLat, $this.currLng, $this.currSouthLat, $this.currWestLng, $this.currNorthLat, $this.currEastLng);
                    // console.log(cntrLat, cntrLng, southLat, westLng, northLat, eastLng);
                    $this.$emit('onChangeMapBounds', {
                        center : center,
                        bounds : bounds
                    });
                }
            });

            // 현재위치 정보
            navigator.geolocation.getCurrentPosition(pos => {
                this.panTo(pos.coords.latitude, pos.coords.longitude);
            }, err => {
                alert(err.message);
            });

        },
        panTo(latVal, lonVal) {
            this.mapInstance.panTo(new kakao.maps.LatLng(latVal, lonVal));
        }
    },
    watch: {
        'options.level'(cur) {
            this.mapInstance.setLevel(cur);
        },
        'options.center'(cur) {
            this.panTo(cur.latVal, cur.lonVal);
        },
        'options.height'(cur) {
            console.log(cur);
            this.$refs.map.style.height = cur; 
            this.mapInstance.relayout();
        }
    },
    mounted() {
        this.initMap();
    }
    
}
</script>

<style scoped>
/* .map {
    height: 600px;
} */
</style>
