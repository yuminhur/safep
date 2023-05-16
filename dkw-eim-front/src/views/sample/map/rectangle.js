const kakao = window.kakao

class Rectangle {
    construct(map, options) {
        this.map = map;
        this.options = options;

        if ( !options ) {
            this.options = {
                strokeWeight  : 4,
                strokeColor   : '#FF00FF',
                strokeOpacity : 0.8,
                strokeStyle   : 'dashed',
                fillColor     : '#00EEEE',
                fillOpacity   : 0.5
            }
        }
    }

    add(data, option) {

        option = option || this.options;

        const rectangle = new kakao.maps.Rectangle({
            map           : map,
            bounds        : new kakao.maps.LatLngBounds(pos.sw, pos.ne),
            strokeWeight  : option.strokeWeight,
            strokeColor   : option.strokeColor,
            strokeOpacity : option.strokeOpacity,
            strokeStyle   : option.strokeStyle,
            fillColor     : option.fillColor,
            fillOpacity   : option.fillOpacity
        });

        data.rectangle = rectangle;
    }

    remove(rectangle) {
        rectangle.setMap(null);
    }

    move(rectangle, pos) {
        rectangle.setBounds(pos.sw, pos.ne);
    }
}

export default Rectangle