const kakao = window.kakao

class Rectangle {
    constructor(map, options) {
        this.map = map;
        this.options = options;

        if ( !options ) {
            this.options = {
                strokeWeight  : 1        , // 선의 두께입니다
                strokeColor   : '#00A0E9', // 선의 색깔입니다
                strokeOpacity : 0.1      , // 선의 불투명도 입니다 1에서 0 사이의 값이며 0에 가까울수록 투명합니다
                strokeStyle   : 'solid'  , // 선의 스타일입니다
                fillColor     : '#00A0E9', // 채우기 색깔입니다
                fillOpacity   : 0.2        // 채우기 불투명도 입니다
            }
        }
    }

    add(data, option) {
        
        option = option || this.options;
        
        const rectangle = new kakao.maps.Rectangle({
            map           : this.map.mapInstance,
            bounds        : this.getBounds(data.latVal, data.lonVal, data.valdRngeDist),
            strokeWeight  : option.strokeWeight,
            strokeColor   : option.strokeColor,
            strokeOpacity : option.strokeOpacity,
            strokeStyle   : option.strokeStyle,
            fillColor     : option.fillColor,
            fillOpacity   : option.fillOpacity
        });

        data.rectangle = rectangle;
    }

    changeBounds(data) {
        data.rectangle.setBounds(this.getBounds(data.latVal, data.lonVal, data.valdRngeDist));
    }

    getBounds(lat, lng, dist) {
        const unitLat = this.getLatPerMeter() * Number(dist);
        const unitLng = this.getLngPerMeter() * Number(dist);

        let southLat = Number(lat) - unitLat;
        let northLat = Number(lat) + unitLat;
        let westLng  = Number(lng) - unitLng;
        let eastLng  = Number(lng) + unitLng;
        
        let sw = new kakao.maps.LatLng(southLat, westLng);
        let ne = new kakao.maps.LatLng(northLat, eastLng);

        return new kakao.maps.LatLngBounds(sw, ne);
    }

    getLatPerMeter() {
        return 1 / (111 * 1000);    // 1미터당 위도차이 0.00000900900900900901
    }

    getLngPerMeter() {
        return 1 / (88.8 * 1000);   // 1미터당 경도차이 0.000011261261261261261
    }

    remove(rectangle) {
        rectangle.setMap(null);
    }

    move(rectangle, pos) {
        rectangle.setBounds(pos.sw, pos.ne);
    }
}

export default Rectangle