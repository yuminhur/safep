const kakao = window.kakao

import GORG_MARKER from '@/static/img/map/gorg_markers_sprite.png'
import GUAR_MARKER from '@/static/img/map/guar_markers_sprite.png'

import SZONE_MARKER from '@/static/img/map/szone_markers_sprite.png'
import DZONE_MARKER from '@/static/img/map/dzone_markers_sprite.png'

class MarkerHandler {

    constructor(map, event) {
        this.map   = map;
        this.event = event;
    }
    /*
    add(dataList, fnConv) {
        dataList.forEach((data) => {
            const pos = fnConv(data);

            const marker = new kakao.maps.Marker({
                map: this.map.mapInstance,
                position: new kakao.maps.LatLng(pos.lat, pos.lng)
            });

            data.marker = {
                marker
            };

            // instance.$$ = {
            //     data,   // reference to user data
            // };

            if ( this.options.markerClicked ) {
                kakao.maps.event.addListener(marker, 'click', () => {
                    this.options.markerClicked(data);
                })
            }
        });
    }
    */

    add(data) {
        
        const cntrPos = new kakao.maps.LatLng(data.latVal, data.lonVal)

        let customImage = '';
        if ( !!data.moveIndex && data.moveIndex > -1 )
        {
            customImage = this.getMovePathMarkerImage(data);;
        }
        else
        {
            customImage = this.getZoneMarkerImage(data);
        }
        
        let marker = new kakao.maps.Marker({
            map      : this.map.mapInstance,
            position : new kakao.maps.LatLng(data.latVal, data.lonVal),
            image    : customImage.normal
        });

        marker.action = {
            normal : customImage.normal,
            click  : customImage.click
        }

        data.cntrPos = cntrPos;
        data.marker  = marker;

        if ( this.event.markerClicked ) {
            kakao.maps.event.addListener(marker, 'click', () => {
                this.event.markerClicked(data);
            });
        }
    }

    move(marker, pos) {
        marker.setPosition(new kakao.maps.LatLng(pos.latVal, pos.lonVal));
    }    

    remove(marker) {
        marker.setMap(null);
    }

    removeAll(dataList) {
        dataList.forEach((data) => {
            this.remove(data.marker);
        });
    }

    // 이동경로 마커
    getMovePathMarkerImage(data) {

        let imageFile = '';
        if ( !!data.moveIndex && data.moveIndex > -1 )
        {
            if ( data.plcClssCd === 'SZONE' ) {
                imageFile = SZONE_MARKER;
            } else {
                imageFile = DZONE_MARKER;
            }
        }
                    
        let MARKER_WIDTH       = 33; // 기본, 클릭 마커의 너비      // 마커 한개의 너비
        let MARKER_HEIGHT      = 38; // 기본, 클릭 마커의 높이      // 마커 한개의 높이
        let OFFSET_X           = 12; // 기본, 클릭 마커의 기준 X좌표
        let OFFSET_Y           = MARKER_HEIGHT; // 기본, 클릭 마커의 기준 Y좌표

        let SPRITE_WIDTH       = 420; // 스프라이트 이미지 너비     // 이미지 크기
        let SPRITE_HEIGHT      = 450; // 스프라이트 이미지 높이     // 이미지 크기

        let markerSize       = new kakao.maps.Size(MARKER_WIDTH, MARKER_HEIGHT);           // 기본, 클릭 마커의 크기
        let markerOffset     = new kakao.maps.Point(OFFSET_X, OFFSET_Y);                   // 기본, 클릭 마커의 기준좌표
        let spriteImageSize  = new kakao.maps.Size(SPRITE_WIDTH, SPRITE_HEIGHT);           // 스프라이트 이미지의 크기

        let width_gap        = 10;
        let height_gap       = 8;

        let x = (MARKER_WIDTH  + width_gap ) * ((data.moveIndex - 1) % 10);                                                 // 스프라이트 이미지에서 마커로 사용할 이미지 X좌표 간격 값
        let y = (MARKER_HEIGHT + height_gap) * parseInt(data.moveIndex / 10);        // 스프라이트 이미지에서 기본, 클릭 마커로 사용할 Y좌표 값

        let normalOrigin = new kakao.maps.Point(x, y);            // 스프라이트 이미지에서 기본 마커로 사용할 영역의 좌상단 좌표

        let normal = this.splitImage(imageFile, markerSize, markerOffset, normalOrigin, spriteImageSize);

        return {
            'normal' : normal,
            'click'  : normal
        }
    }

    // 공공/사용자 마커
    getZoneMarkerImage(data) {

        let imageFile = '';
        let markerIndex = 0;
        
        if ( data.locApntCd === 'GORG' ) {
            imageFile = GORG_MARKER;
        } else if ( data.locApntCd === 'GUAR' ) {
            imageFile = GUAR_MARKER;
        } else {
            imageFile = '';
        }

        if ( data.plcClssCd === 'SZONE' ) {
            markerIndex = 0;
        } else if ( data.plcClssCd === 'DZONE' ) {

            if ( data.locApntCd === 'GORG' ) {

                // 유흥/유해
                if ( data.plcCd === 'DEHM' ) {
                    markerIndex = 1;
                }
                // 공사/위험물
                else if ( data.plcCd === 'DECG' ) {
                    markerIndex = 2;
                }
                // 교통사고다발
                else if ( data.plcCd === 'ACDZ' ) {
                    markerIndex = 3;
                }
                // 우범지역
                else if ( data.plcCd === 'CRMN' ) {
                    markerIndex = 4;
                } else {
                    markerIndex = -1;
                }

            } else {
                markerIndex = 1;
            }
        }

        // console.log(imageFile);
        // console.log(markerIndex);

        let MARKER_WIDTH       = 33; // 기본, 클릭 마커의 너비      // 마커 한개의 너비
        let MARKER_HEIGHT      = 38; // 기본, 클릭 마커의 높이      // 마커 한개의 높이
        let OFFSET_X           = 12; // 기본, 클릭 마커의 기준 X좌표
        let OFFSET_Y           = MARKER_HEIGHT; // 기본, 클릭 마커의 기준 Y좌표

        let SPRITE_WIDTH       = 76; // 스프라이트 이미지 너비     // 이미지 크기
        let SPRITE_HEIGHT      = 222; // 스프라이트 이미지 높이     // 이미지 크기
        if ( data.locApntCd === 'GUAR' ) {
            SPRITE_HEIGHT = 84;
        }

        let WIDTH_GAP          = 10; // 스프라이트 이미지에서 마커간 간격
        let HEIGHT_GAP         =  8; // 스프라이트 이미지에서 마커간 간격
    
        let markerSize       = new kakao.maps.Size(MARKER_WIDTH, MARKER_HEIGHT);           // 기본, 클릭 마커의 크기
        let markerOffset     = new kakao.maps.Point(OFFSET_X, OFFSET_Y);                   // 기본, 클릭 마커의 기준좌표
        let spriteImageSize  = new kakao.maps.Size(SPRITE_WIDTH, SPRITE_HEIGHT);           // 스프라이트 이미지의 크기

        let gapX         = (MARKER_WIDTH + WIDTH_GAP);                 // 스프라이트 이미지에서 마커로 사용할 이미지 X좌표 간격 값
        let originY      = (MARKER_HEIGHT + HEIGHT_GAP) * markerIndex;        // 스프라이트 이미지에서 기본, 클릭 마커로 사용할 Y좌표 값
        let normalOrigin = new kakao.maps.Point(0, originY);            // 스프라이트 이미지에서 기본 마커로 사용할 영역의 좌상단 좌표
        let clickOrigin  = new kakao.maps.Point(gapX, originY);         // 스프라이트 이미지에서 마우스오버 마커로 사용할 영역의 좌상단 좌표


        // console.log(SPRITE_HEIGHT);
        // console.log(originY);

        // 기본 마커이미지, 오버 마커이미지, 클릭 마커이미지를 생성합니다
        let normal = this.splitImage(imageFile, markerSize    , markerOffset    , normalOrigin, spriteImageSize);
        let click  = this.splitImage(imageFile, markerSize    , markerOffset    , clickOrigin , spriteImageSize);

        return {
            'normal' : normal,
            'click'  : click
        }
    }

    splitImage(imageFile, markerSize, offset, spriteOrigin, spriteImageSize) {

        let markerImage = new kakao.maps.MarkerImage (
            imageFile, // 스프라이트 마커 이미지 URL
            markerSize, // 마커의 크기
            {
                offset       : offset,          // 마커 이미지에서의 기준 좌표
                spriteOrigin : spriteOrigin,    // 스트라이프 이미지 중 사용할 영역의 좌상단 좌표
                spriteSize   : spriteImageSize  // 스프라이트 이미지의 크기
            }
        );
        
        return markerImage;
    }
}

export default MarkerHandler