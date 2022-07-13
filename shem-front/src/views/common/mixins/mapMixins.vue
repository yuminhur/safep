<script>

import { WebUtil } from '@/utils/webUtil.js'
// mixin 객체 생성

import GORG_MARKER from '@/static/img/map/gorg_markers_sprite.png'
import GUAR_MARKER from '@/static/img/map/guar_markers_sprite.png'

import SZONE_MARKER from '@/static/img/map/szone_markers_sprite.png'
import DZONE_MARKER from '@/static/img/map/dzone_markers_sprite.png'

const PI = 3.14159265;
const R  = 6371.01;

const ZONE_LIMIT_LENGTH = 1000;

const MAP_LEVEL = 4;

const mapMixins = {
    data () {
        return {
            CURR_POS_MOVE_YN : 'N',
            currLat: 33.450701,
            currLng: 126.570667,
            currSouthLat : 0.0,
            currNorthLat : 0.0,
            currWestLng  : 0.0,
            currEastLng  : 0.0,
            map: null,
            geocoder: null,
            markerImage: {
                plcCd     : '',
                plcClssCd : '',
                locApntCd : ''
            },
            rectOptions: {
                strokeWeight  : 1        , // 선의 두께입니다
                strokeColor   : '#00A0E9', // 선의 색깔입니다
                strokeOpacity : 0.1      , // 선의 불투명도 입니다 1에서 0 사이의 값이며 0에 가까울수록 투명합니다
                strokeStyle   : 'solid'  , // 선의 스타일입니다
                fillColor     : '#00A0E9', // 채우기 색깔입니다
                fillOpacity   : 0.2        // 채우기 불투명도 입니다
            },
            selectedMarker: null,
            draw: {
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
            zoneList: [],
        }
    },
    methods: {
        init: function() {
            let $this = this;
        },
        initMap: function() {
            let $this = this;
            $this.CURR_POS_MOVE_YN = 'N';
            if (window.kakao && window.kakao.maps) {
                $this.getMap();
            } else {
                const script = document.createElement("script");
                script.src = "//dapi.kakao.com/v2/maps/sdk.js?autoload=false&appkey=e9404310d886e0de8d93c2409516f9c0&libraries=services";
                /* global kakao */
                script.onload = () => kakao.maps.load($this.getMap);
                document.head.appendChild(script);
            }
        },
        getMap: function() { 
            let $this = this;
            if ( !$this.map ) {
                
                $this.map = new kakao.maps.Map(document.getElementById('map'), {
                    center: $this.getLatLng($this.currLat, $this.currLng),
                    level : MAP_LEVEL
                }); 

                navigator.geolocation.getCurrentPosition(pos => {
                    $this.currLat = pos.coords.latitude;
                    $this.currLng = pos.coords.longitude;
                    if ( $this.CURR_POS_MOVE_YN === 'Y' ) {
                        $this.panTo($this.getLatLng($this.currLat, $this.currLng));
                    }
                }, err => {
                    alert(err.message);
                });

                // 지도에 클릭 이벤트를 등록합니다
                kakao.maps.event.addListener($this.map, 'click', function(mouseEvent) {
                                    
                    // 마커 표시가능 상태
                    if ( $this.draw.flag )
                    {
                        // 중심좌표 셋팅
                        $this.draw.cntrPos = mouseEvent.latLng; 
                        $this.draw.latVal  = $this.draw.cntrPos.getLat();
                        $this.draw.lonVal  = $this.draw.cntrPos.getLng();
                        
                        if ( !$this.selectedMarker ) {
                            // 선택된 마커가 없는 경우 마커를 생성한다.
                            let marker = $this.setMarker($this.draw.cntrPos, $this.markerImage);
                            $this.draw.marker = marker;
                            $this.draw.marker.setImage($this.draw.marker.clickImage);
                            $this.selectedMarker = $this.draw.marker;

                        } else {
                            // 선택된 마커가 있는 경우 선택된 마커를 이동시켜준다.
                            $this.selectedMarker.setPosition($this.draw.cntrPos);
                        }

                        $this.setRectangle();

                        // 법정동 주소를 가져온다.
                        $this.searchAddrFromCoords($this.draw.cntrPos, $this.getAddrCallback);

                    }
                });

                // 지도레벨이 변경되었거나 지도가 이동이 되었을 경우 발생하는 이벤트
                kakao.maps.event.addListener($this.map, 'idle', function() {

                    // 지도레벨이 8정도이면 마커를 분간하기 어려움
                    if ( $this.map.getLevel() < 8 )
                    {
                        const bounds = $this.map.getBounds();
                        const sw = bounds.getSouthWest();
                        const ne = bounds.getNorthEast();
                        const southLat = sw.getLat();
                        const westLng  = sw.getLng();
                        const northLat = ne.getLat();
                        const eastLng  = ne.getLng();
                        
                        const center  = $this.map.getCenter();
                        const cntrLat = center.getLat();                    
                        const cntrLng = center.getLng();

                        $this.currLat = cntrLat;
                        $this.currLng = cntrLng,
                        $this.currSouthLat = southLat,
                        $this.currNorthLat = northLat,
                        $this.currWestLng  = westLng,
                        $this.currEastLng  = eastLng,

                        // console.log($this.currLat, $this.currLng, $this.currSouthLat, $this.currWestLng, $this.currNorthLat, $this.currEastLng);
                        // console.log(cntrLat, cntrLng, southLat, westLng, northLat, eastLng);
                        $this.emitter.emit('onChangeMapBounds');
                    }
                });
            }

            return $this.map;
        },
        
        getRectBound(center, radius) {
            let $this = this;
            
            // 위도거리 : 1도=111Km
            // 경도거리 위도37도기준 1도=88.8km

            const unitLat = $this.getLatPerMeter() * radius;
            const unitLng = $this.getLngPerMeter() * radius;

            let southLat = center.getLat() - unitLat;
            let southLng = center.getLng();

            let northLat = center.getLat() + unitLat;
            let northLng = center.getLng();

            let westLat = center.getLat();
            let westLng = center.getLng() - unitLng;

            let eastLat = center.getLat();
            let eastLng = center.getLng() + unitLng;

            // console.log(northLat, center.getLat(), southLat);
            // console.log(westLng, center.getLng(), eastLng);

            // console.log(center.getLat(), center.getLng());
            // console.log(southLat, westLng);
            // console.log(northLat, eastLng);

            let sw = $this.getLatLng(southLat, westLng);
            let ne = $this.getLatLng(northLat, eastLng);

            $this.draw.swstLatVal = southLat;
            $this.draw.nestLatVal = northLat;
            $this.draw.swstLonVal = westLng;
            $this.draw.nestLonVal = eastLng;
            
            // 사각형을 구성하는 영역정보를 생성합니다
            // 사각형을 생성할 때 영역정보는 LatLngBounds 객체로 넘겨줘야 합니다
            let rectangleBounds = new kakao.maps.LatLngBounds(sw, ne);

            return rectangleBounds;
        },
        setRectangle: function(pos, dist) {

            let $this = this;
            let noParam = 'N';
            let rectangle = null;

            if ( !pos ) {
                pos = $this.draw.cntrPos;
                noParam = 'Y';
            }

            if ( !dist ) {
                dist = $this.draw.valdRngeDist;
            }

            let rectangleBounds = $this.getRectBound(pos, dist);
            
            if ( noParam == "Y" )
            {
                if ( !$this.draw.rectangle ) {
                    $this.draw.rectangle = new kakao.maps.Rectangle($this.rectOptions);
                } else {
                    $this.draw.rectangle.setMap(null);
                }

                $this.draw.rectangle.setBounds(rectangleBounds);

                $this.draw.rectangle.setMap($this.map);
            }
            else
            {
                rectangle = new kakao.maps.Rectangle($this.rectOptions);

                rectangle.setBounds(rectangleBounds);

                rectangle.setMap($this.map);
            }

            return rectangle;
        },
        getLatLng: function(lat, lng) {
            if ( typeof lat === 'object' ) {
                if ( WebUtil.isNotNull(lat.lat) && WebUtil.isNotNull(lat.lng) ) {
                    return new kakao.maps.LatLng(lat.lat, lat.lng);
                } else {
                    console.log('params is not exists.');
                }
            } else {
                if ( WebUtil.isNotNull(lat) && WebUtil.isNotNull(lng) ) {
                    return new kakao.maps.LatLng(lat, lng);
                } else {
                    console.log('params is not exists.');
                }
            }
        },
        setTraker: function(marker) {

            let $this = this;

            // MarkerTracker를 생성합니다.
            let markerTracker = new MarkerTracker($this.map, marker);

            // marker의 추적을 시작합니다.
            markerTracker.run();
        },
        /**
         * @Param pos Object(lat, lng)
         * @Param markerImage Object ( marker )
         * @Param params Object( overlay )
         */
        setMarker: function(pos, markerImage, cstmOvrlay) {
            let $this = this;
            let marker = null;
            if ( WebUtil.isNotNull(pos.getLat()) && WebUtil.isNotNull(pos.getLng()) ) {

                marker = $this.addMarker(pos, markerImage, cstmOvrlay);
                
                // $this.setTraker(marker);
                if ( !!marker && !!marker.locNo ) {
                    $this.draw.locNo = marker.locNo;
                }
                
            } else {
                console.log('set marker position not exists.')
            }

            return marker;
        },
        /**
         * point : 중심 위도/경도를 가지는 Position 객체
         * title : 마커의 타이틀
         * index : 스프라이트 이미지의 이미지 인덱스(normal, mouseOver, click 이런 이미지를 한 이미지파일에 합쳐져 있는 것)
         */
        addMarker: function(pos, markerImage, cstmOvrlay) {
            let $this = this;

            let marker = null;

            if ( WebUtil.isNotNull(pos.getLat()) && WebUtil.isNotNull(pos.getLng()) ) {

                // 마커 이미지로 변경하려면 아래 함수에서 이미지 경로 및 사이즈를 변경해야 함
                let customImage = null;
                
                if ( !!markerImage.moveIndex && markerImage.moveIndex > -1 )
                {
                    customImage = $this.getMovePathMarkerImage(markerImage);
                    marker = new kakao.maps.Marker({
                        map     : $this.map,
                        position: pos,
                        image   : customImage
                    });

                    if ( !!cstmOvrlay ) {
                        kakao.maps.event.addListener(marker, 'click', function() {
                            if ( WebUtil.isNull(marker.showCstmOvrlay) ) {
                                marker.showCstmOvrlay = false;
                            }

                            marker.showCstmOvrlay = !marker.showCstmOvrlay;

                            if ( !!marker.showCstmOvrlay ) {
                                cstmOvrlay.setMap($this.map);
                            } else {
                                cstmOvrlay.setMap(null);
                            }
                        });
                    }
                }
                else
                {
                    customImage = $this.getZoneMarkerImage(markerImage);
                
                    // 마커를 생성하고 이미지는 기본 마커 이미지를 사용합니다
                    if ( !!customImage.normal )
                    {
                        marker = new kakao.maps.Marker({
                            map     : $this.map,
                            position: pos,
                            image   : customImage.normal
                        });

                        // 마커 객체에 마커아이디와 마커의 기본 이미지를 추가합니다
                        if ( WebUtil.isNotNull($this.draw.locNo) ) {
                            marker.locNo = $this.draw.locNo;
                        }
                        marker.normalImage = customImage.normal;
                        marker.clickImage  = customImage.click;
                    }

                    // 마커에 click 이벤트를 등록합니다
                    if ( markerImage.locApntCd === 'GUAR' && !!customImage.click )
                    {
                        kakao.maps.event.addListener(marker, 'click', function() {
                            
                            // 선택된 마커가 없는 경우와 마커선택을 변경하는 경우가 있음
                            if ( $this.selectedMarker !== marker ) {

                                if ( !!$this.selectedMarker ) {
                                    $this.draw.flag = false;
                                    $this.selectedMarker.setImage($this.selectedMarker.normalImage);
                                }

                                $this.setExistedMarker(marker);

                                marker.setImage(marker.clickImage);

                                $this.selectedMarker = marker;

                                // $this.emitter.emit('onSelectedMarker', marker.locNo);
                                
                            }

                            // 클릭된 마커를 현재 클릭된 마커 객체로 설정합니다
                            $this.selectedMarker = marker;
                        });
                    }
                }

                // $this.draw.marker = marker;
            } else {
                console.log('add marker position not exists.')
            }

            return marker;
        },
        setExistedMarker: function(marker) {
            let $this = this;
            const zone = _.find($this.zoneList, (zone) => zone.locNo === marker.locNo);
            if ( !!zone ) {
                $this.draw      = zone;
                // $this.draw.flag = true;
            }

        },
        deleteMarker: function() {

            let $this = this;
            $this.draw.marker.setMap(null);
            $this.selectedMarker.setMap(null);
            if ( WebUtil.isNotNull($this.draw.cstmOvrlay) ) {
                $this.draw.cstmOvrlay.setMap(null);
            }
        },
        makeCustomOverlay: function(pos, params) {
            let $this = this;
            let cstmOvrlay  = null;
            if ( !!pos && WebUtil.isNotNull(pos.getLat()) || WebUtil.isNotNull(pos.getLng()) )
            {
                let title = params.title;
                let cntn  = params.cntn;

                let openPopTag = '';
                if ( params.linkYn === 'Y' ) {
                    openPopTag = '<a href="' + window.location.origin + '/#/map/hist/' + params.params.stdtNo + '/' + params.params.dgemHistSeq + '" style="color:blue;" target="_blank">상세보기</a>';
                }

                let iwContent    = '<div class="cstmOvrlay" style="margin-top: -130px; width: 180px; height: 80px; background-color: white;">' + title + '<br>' + cntn + '<br>' + openPopTag + '</div>';
                
                cstmOvrlay  = new kakao.maps.CustomOverlay({
                    position  : pos, 
                    content   : iwContent,
                    yAnchor   : 1
                });

                // $this.draw.cstmOvrlay = cstmOvrlay;
                // cstmOvrlay.setMap($this.map);
            }
            else
            {
                WebUtil.alert('정보창을 생성하려면 위치정보가 필요합니다.');
            }

            return cstmOvrlay;
        },

        /**
         * 지역설정
         */
        setStart: function() {
            let $this = this;

            if ( $this.zoneList.length === ZONE_LIMIT_LENGTH ) {
                WebUtil.alert({msg : '지역설정은 ' + ZONE_LIMIT_LENGTH + '개까지만 할 수 있습니다.'});
            } else {
                if ( !$this.draw || !$this.draw.flag ) {
                    if ( !!$this.selectedMarker ) {
                        $this.selectedMarker.setImage($this.selectedMarker.normalImage);
                        $this.selectedMarker = null;
                    }
                    $this.initDrawValue();
                    $this.draw.flag = true;
                } else {
                    WebUtil.alert('현재 지역설정 중입니다.\n먼저 설정종료를 하시기 바랍니다.');
                }
            }
        },
        setEnd: function() {
            let $this = this;

            if ( !!$this.selectedMarker ) {
                $this.selectedMarker.setImage($this.selectedMarker.normalImage);
                $this.selectedMarker = null;
            }

            if ( !!$this.draw.marker ) {
                $this.draw.marker.setImage($this.draw.marker.normalImage);
            }

            // $this.zoneList.push($this.draw);
            // $this.initDrawValue();
        },
        getMovePathMarkerImage(markerImage) {
            let $this = this;
            let imageFile = '';
            if ( !!markerImage.moveIndex && markerImage.moveIndex > -1 )
            {
                if ( markerImage.plcClssCd === 'SZONE' ) {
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

            let x = (MARKER_WIDTH  + width_gap ) * ((markerImage.moveIndex - 1) % 10);                                                 // 스프라이트 이미지에서 마커로 사용할 이미지 X좌표 간격 값
            let y = (MARKER_HEIGHT + height_gap) * parseInt(markerImage.moveIndex / 10);        // 스프라이트 이미지에서 기본, 클릭 마커로 사용할 Y좌표 값

            let normalOrigin = new kakao.maps.Point(x, y);            // 스프라이트 이미지에서 기본 마커로 사용할 영역의 좌상단 좌표

            let normal = $this.splitImage(imageFile, markerSize, markerOffset, normalOrigin, spriteImageSize);

            return normal;
        },
        getZoneMarkerImage(markerImage) {

            let $this = this;

            let imageFile = '';
            let markerIndex = 0;
            // console.log(markerImage);
            if ( markerImage.locApntCd === 'GORG' ) {
                imageFile = GORG_MARKER;
            } else if ( markerImage.locApntCd === 'GUAR' ) {
                imageFile = GUAR_MARKER;
            } else {
                imageFile = '';
            }

            if ( markerImage.plcClssCd === 'SZONE' ) {
                markerIndex = 0;
            } else if ( markerImage.plcClssCd === 'DZONE' ) {

                if ( markerImage.locApntCd === 'GORG' ) {

                    // 유흥/유해
                    if ( markerImage.plcCd === 'DEHM' ) {
                        markerIndex = 1;
                    }
                    // 공사/위험물
                    else if ( markerImage.plcCd === 'DECG' ) {
                        markerIndex = 2;
                    }
                    // 교통사고다발
                    else if ( markerImage.plcCd === 'ACDZ' ) {
                        markerIndex = 3;
                    }
                    // 우범지역
                    else if ( markerImage.plcCd === 'CRMN' ) {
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
            if ( markerImage.locApntCd === 'GUAR' ) {
                SPRITE_HEIGHT = 84;
            }

            let WIDTH_GAP          = 10; // 스프라이트 이미지에서 마커간 간격
            let HEIGHT_GAP         =  8; // 스프라이트 이미지에서 마커간 간격

            // if ( markerImage.locApntCd === 'GUAR' ) {
            //     WIDTH_GAP  = 6;
            //     HEIGHT_GAP = 6;
            // } else {
            //     if ( markerImage.plcClssCd === 'DZONE' ) {
            //         WIDTH_GAP  = 4;
            //         HEIGHT_GAP = 5;
            //     }
            // }
        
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
            let normal = $this.splitImage(imageFile, markerSize    , markerOffset    , normalOrigin, spriteImageSize);
            let click  = $this.splitImage(imageFile, markerSize    , markerOffset    , clickOrigin , spriteImageSize);

            return {
                'normal' : normal,
                'click'  : click
            }
        },
        splitImage: function(imageFile, markerSize, offset, spriteOrigin, spriteImageSize) {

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
        },
        initDrawValue: function() {
            this.draw = {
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
            };
            this.selectedMarker = null;
        },
        setDraw: function(params) {
            
            if ( WebUtil.isNull(params.cntrPos) && WebUtil.isNotNull(params.latVal) && WebUtil.isNotNull(params.lonVal) ) {
                params.cntrPos = this.getLatLng(params.latVal, params.lonVal);
            }

            this.draw = {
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
        },
        getGeocoder: function() {
            // 주소-좌표 변환 객체를 생성합니다
            if ( !this.geocoder ) {
                this.geocoder = new kakao.maps.services.Geocoder();
            }
        },
        // 좌표로 법정동 상세 주소 정보를 요청합니다
        searchAddrFromCoords(coords, callback) {
            this.getGeocoder();
            this.geocoder.coord2Address(coords.getLng(), coords.getLat(), callback);
        },
        getAddrCallback: function(result, status) {
            let $this = this;
            if ( status === kakao.maps.services.Status.OK )
            {
                if ( !!result[0].road_address ) {
                    const road_address = result[0].road_address;
                    $this.draw.pstno    = road_address.zone_no;
                    $this.draw.addrBase = road_address.address_name;
                    $this.draw.addrSpec = road_address.building_name;
                } else if ( !!result[0].address ) {
                    const address = result[0].address;
                    $this.draw.postno   = address.zip_code;
                    $this.draw.addrBase = address.region_1depth_name + ' ' + address.region_2depth_name + ' ' + address.region_3depth_name;
                    $this.draw.addrSpec = address.main_address_no;
                    if ( WebUtil.isNotNull(address.sub_address_no) ) {
                        $this.draw.addrSpec = $this.draw.addrSpec + '-' + address.sub_address_no;
                    }
                } else {
                    console.log('주소가 당췌 모냐?');
                }

                // console.log($this.draw.pstno);
                // console.log($this.draw.addrBase);
                // console.log($this.draw.addrSpec);
            }  
        },
        
        zoomIn: function() {
            this.map.setLevel(this.map.getLevel() - 1);
        },
        zoomOut: function() {
            this.map.setLevel(this.map.getLevel() + 1);
        },
        panTo: function(pos) {
            if ( !pos ) {
                pos = this.draw.cntrPos;
            }

            if ( !!this.map ) {
                try {
                    this.map.panTo(pos); 
                } catch ( e ) {
                    console.log(e);
                }
                
            }
        },
        setCenter: function(pos) {
            if ( !pos ) {
                pos = this.draw.cntrPos;
            }

            if ( !!this.map ) {
                try {
                    this.map.setCenter(pos); 
                } catch ( e ) {
                    console.log(e);
                }
                
            }
        },
        // 위도거리 : 1도=111Km
        // 경도거리 위도37도기준 1도=88.8km
        getLatPerMeter: function() {
            return 1 / (111 * 1000);    // 1미터당 위도차이 0.00000900900900900901
        },
        getLngPerMeter: function(lat) {
            return 1 / (88.8 * 1000);   // 1미터당 경도차이 0.000011261261261261261
        },
        // getLatPerMeter: function(lat) {
        //     const dist = 2 * PI * R * Math.cos(lat) / 360;
        //     return 1 / dist;
        // },
        getDistance : function(lat0, lat1, lon0, lon1) {
	        return R * Math.acos(
                            Math.sin(lat0 / 180 * PI) * Math.sin(lat1 / 180 * PI)
                          + Math.cos(lat0 / 180 * PI) * Math.cos(lat1 / 180 * PI) * Math.cos((lon1 - lon0) / 180 * PI)
                       );
        },
        getLatitude: function(lat0, lon0, dist) {
	        return lat0 + (dist / R) * 180 / PI;
        },
        getLongitude: function(lat0, lon0, dist) {
	        return lon0 + Math.acos(
                            (Math.cos(dist / R) - Math.pow(Math.sin(lat0 / 180 * PI), 2))
                           / Math.pow(Math.cos(lat0 / 180 * PI), 2)
                          ) * 180 / PI;
        },
        getLongitudeMinus: function(lat0, lon0, dist) {
	        return lon0 - Math.acos(
                            (Math.cos(dist / R) - Math.pow(Math.sin(lat0 / 180 * PI), 2))
                           / Math.pow(Math.cos(lat0 / 180 * PI), 2)
                          ) * 180 / PI;
        }
    },
    watch : {
        'draw.valdRngeDist': function(newVal, oldVal) {
            // console.log(newVal, oldVal);
            if ( newVal != oldVal ) {
                
                if ( !!this.draw.rectangle ) {
                    
                    let rectangleBounds = this.getRectBound(this.draw.cntrPos, this.draw.valdRngeDist);
                    this.draw.rectangle.setBounds(rectangleBounds);

                    // 지도에 사각형을 표시합니다
                    this.draw.rectangle.setMap(this.map);
                }
            }
        },
        
    },
    beforeCreated: function(){
        // console.log(":::::::: mixin beforeCreated ::::::::");
    },
    created: function(){
        // console.log(":::::::: mixin created ::::::::");
    },
    beforeMount: function(){
        //console.log(":::::::: mixin beforeMount ::::::::");
    },
    mounted: function(){

    },
    beforeUpdate: function(){
        //console.log(":::::::: mixin beforeUpdate ::::::::");
    },
    updated: function(){
        //console.log(":::::::: mixin updated ::::::::");
    },
    beforeDestroy: function(){
        //console.log(":::::::: mixin beforeDestroy ::::::::");
    },
    destroyed: function(){
        //console.log(":::::::: mixin destroyed ::::::::");
    }
}

/**
 * 지도 영역 외부에 존재하는 마커를 추적하는 기능을 가진 객체입니다.
 * 클리핑 알고리즘을 사용하여 tracker의 좌표를 구하고 있습니다.
 */
function MarkerTracker(map, target) {
    // 클리핑을 위한 outcode
    var OUTCODE = {
        INSIDE: 0, // 0b0000
        TOP: 8, //0b1000
        RIGHT: 2, // 0b0010
        BOTTOM: 4, // 0b0100
        LEFT: 1 // 0b0001
    };
    
    // viewport 영역을 구하기 위한 buffer값
    // target의 크기가 60x60 이므로 
    // 여기서는 지도 bounds에서 상하좌우 30px의 여분을 가진 bounds를 구하기 위해 사용합니다.
    var BOUNDS_BUFFER = 30;
    
    // 클리핑 알고리즘으로 tracker의 좌표를 구하기 위한 buffer값
    // 지도 bounds를 기준으로 상하좌우 buffer값 만큼 축소한 내부 사각형을 구하게 됩니다.
    // 그리고 그 사각형으로 target위치와 지도 중심 사이의 선을 클리핑 합니다.
    // 여기서는 tracker의 크기를 고려하여 40px로 잡습니다.
    var CLIP_BUFFER = 40;

    // trakcer 엘리먼트
    var tracker = document.createElement('div');
    tracker.className = 'tracker';

    // 내부 아이콘
    var icon = document.createElement('div');
    icon.className = 'icon';

    // 외부에 있는 target의 위치에 따라 회전하는 말풍선 모양의 엘리먼트
    var balloon = document.createElement('div');
    balloon.className = 'balloon';

    tracker.appendChild(balloon);
    tracker.appendChild(icon);

    map.getNode().appendChild(tracker);

    // traker를 클릭하면 target의 위치를 지도 중심으로 지정합니다.
    tracker.onclick = function() {
        map.setCenter(target.getPosition());
        setVisible(false);
    };

    // target의 위치를 추적하는 함수
    function tracking() {
        var proj = map.getProjection();
        
        // 지도의 영역을 구합니다.
        var bounds = map.getBounds();
        
        // 지도의 영역을 기준으로 확장된 영역을 구합니다.
        var extBounds = extendBounds(bounds, proj);

        // target이 확장된 영역에 속하는지 판단하고
        if (extBounds.contain(target.getPosition())) {
            // 속하면 tracker를 숨깁니다.
            setVisible(false);
        } else {
            // target이 영역 밖에 있으면 계산을 시작합니다.
            

            // 지도 bounds를 기준으로 클리핑할 top, right, bottom, left를 재계산합니다.
            //
            //  +-------------------------+
            //  | Map Bounds              |
            //  |   +-----------------+   |
            //  |   | Clipping Rect   |   |
            //  |   |                 |   |
            //  |   |        *       (A)  |     A
            //  |   |                 |   |
            //  |   |                 |   |
            //  |   +----(B)---------(C)  |
            //  |                         |
            //  +-------------------------+
            //
            //        B
            //
            //                                       C
            // * 은 지도의 중심,
            // A, B, C가 TooltipMarker의 위치,
            // (A), (B), (C)는 각 TooltipMarker에 대응하는 tracker입니다.
            // 지도 중심과 각 TooltipMarker를 연결하는 선분이 있다고 가정할 때,
            // 그 선분과 Clipping Rect와 만나는 지점의 좌표를 구해서
            // tracker의 위치(top, left)값을 지정해주려고 합니다.
            // tracker 자체의 크기가 있기 때문에 원래 지도 영역보다 안쪽의 가상 영역을 그려
            // 클리핑된 지점을 tracker의 위치로 사용합니다.
            // 실제 tracker의 position은 화면 좌표가 될 것이므로 
            // 계산을 위해 좌표 변환 메소드를 사용하여 모두 화면 좌표로 변환시킵니다.
            
            // TooltipMarker의 위치
            var pos = proj.containerPointFromCoords(target.getPosition());
            
            // 지도 중심의 위치
            var center = proj.containerPointFromCoords(map.getCenter());

            // 현재 보이는 지도의 영역의 남서쪽 화면 좌표
            var sw = proj.containerPointFromCoords(bounds.getSouthWest());
            
            // 현재 보이는 지도의 영역의 북동쪽 화면 좌표
            var ne = proj.containerPointFromCoords(bounds.getNorthEast());
            
            // 클리핑할 가상의 내부 영역을 만듭니다.
            var top = ne.y + CLIP_BUFFER;
            var right = ne.x - CLIP_BUFFER;
            var bottom = sw.y - CLIP_BUFFER;
            var left = sw.x + CLIP_BUFFER;

            // 계산된 모든 좌표를 클리핑 로직에 넣어 좌표를 얻습니다.
            var clipPosition = getClipPosition(top, right, bottom, left, center, pos);
            
            // 클리핑된 좌표를 tracker의 위치로 사용합니다.
            tracker.style.top = clipPosition.y + 'px';
            tracker.style.left = clipPosition.x + 'px';

            // 말풍선의 회전각을 얻습니다.
            var angle = getAngle(center, pos);
            
            // 회전각을 CSS transform을 사용하여 지정합니다.
            // 브라우저 종류에따라 표현되지 않을 수도 있습니다.
            // https://caniuse.com/#feat=transforms2d
            balloon.style.cssText +=
                '-ms-transform: rotate(' + angle + 'deg);' +
                '-webkit-transform: rotate(' + angle + 'deg);' +
                'transform: rotate(' + angle + 'deg);';

            // target이 영역 밖에 있을 경우 tracker를 노출합니다.
            setVisible(true);
        }
    }

    // 상하좌우로 BOUNDS_BUFFER(30px)만큼 bounds를 확장 하는 함수
    //
    //  +-----------------------------+
    //  |              ^              |
    //  |              |              |
    //  |     +-----------------+     |
    //  |     |                 |     |
    //  |     |                 |     |
    //  |  <- |    Map Bounds   | ->  |
    //  |     |                 |     |
    //  |     |                 |     |
    //  |     +-----------------+     |
    //  |              |              |
    //  |              v              |
    //  +-----------------------------+
    //  
    // 여기서는 TooltipMaker가 완전히 안보이게 되는 시점의 영역을 구하기 위해서 사용됩니다.
    // TooltipMarker는 60x60 의 크기를 가지고 있기 때문에 
    // 지도에서 완전히 사라지려면 지도 영역을 상하좌우 30px만큼 더 드래그해야 합니다.
    // 이 함수는 현재 보이는 지도 bounds에서 상하좌우 30px만큼 확장한 bounds를 리턴합니다.
    // 이 확장된 영역은 TooltipMarker가 화면에서 보이는지를 판단하는 영역으로 사용됩니다.
    function extendBounds(bounds, proj) {
        // 주어진 bounds는 지도 좌표 정보로 표현되어 있습니다.
        // 이것을 BOUNDS_BUFFER 픽셀 만큼 확장하기 위해서는
        // 픽셀 단위인 화면 좌표로 변환해야 합니다.
        var sw = proj.pointFromCoords(bounds.getSouthWest());
        var ne = proj.pointFromCoords(bounds.getNorthEast());

        // 확장을 위해 각 좌표에 BOUNDS_BUFFER가 가진 수치만큼 더하거나 빼줍니다.
        sw.x -= BOUNDS_BUFFER;
        sw.y += BOUNDS_BUFFER;

        ne.x += BOUNDS_BUFFER;
        ne.y -= BOUNDS_BUFFER;

        // 그리고나서 다시 지도 좌표로 변환한 extBounds를 리턴합니다.
        // extBounds는 기존의 bounds에서 상하좌우 30px만큼 확장된 영역 객체입니다.  
        return new kakao.maps.LatLngBounds(
                        proj.coordsFromPoint(sw),proj.coordsFromPoint(ne));
        
    }


    // Cohen–Sutherland clipping algorithm
    // 자세한 내용은 아래 위키에서...
    // https://en.wikipedia.org/wiki/Cohen%E2%80%93Sutherland_algorithm
    function getClipPosition(top, right, bottom, left, inner, outer) {
        function calcOutcode(x, y) {
            var outcode = OUTCODE.INSIDE;

            if (x < left) {
                outcode |= OUTCODE.LEFT;
            } else if (x > right) {
                outcode |= OUTCODE.RIGHT;
            }

            if (y < top) {
                outcode |= OUTCODE.TOP;
            } else if (y > bottom) {
                outcode |= OUTCODE.BOTTOM;
            }

            return outcode;
        }

        var ix = inner.x;
        var iy = inner.y;
        var ox = outer.x;
        var oy = outer.y;

        var code = calcOutcode(ox, oy);

        while(true) {
            if (!code) {
                break;
            }

            if (code & OUTCODE.TOP) {
                ox = ox + (ix - ox) / (iy - oy) * (top - oy);
                oy = top;
            } else if (code & OUTCODE.RIGHT) {
                oy = oy + (iy - oy) / (ix - ox) * (right - ox);        
                ox = right;
            } else if (code & OUTCODE.BOTTOM) {
                ox = ox + (ix - ox) / (iy - oy) * (bottom - oy);
                oy = bottom;
            } else if (code & OUTCODE.LEFT) {
                oy = oy + (iy - oy) / (ix - ox) * (left - ox);     
                ox = left;
            }

            code = calcOutcode(ox, oy);
        }

        return {x: ox, y: oy};
    }

    // 말풍선의 회전각을 구하기 위한 함수
    // 말풍선의 anchor가 TooltipMarker가 있는 방향을 바라보도록 회전시킬 각을 구합니다.
    function getAngle(center, target) {
        var dx = target.x - center.x;
        var dy = center.y - target.y ;
        var deg = Math.atan2( dy , dx ) * 180 / Math.PI; 

        return ((-deg + 360) % 360 | 0) + 90;
    }
    
    // tracker의 보임/숨김을 지정하는 함수
    function setVisible(visible) {
        tracker.style.display = visible ? 'block' : 'none';
    }
    
    // Map 객체의 'zoom_start' 이벤트 핸들러
    function hideTracker() {
        setVisible(false);
    }
    
    // target의 추적을 실행합니다.
    this.run = function() {
        kakao.maps.event.addListener(map, 'zoom_start', hideTracker);
        kakao.maps.event.addListener(map, 'zoom_changed', tracking);
        kakao.maps.event.addListener(map, 'center_changed', tracking);
        tracking();
    };
    
    // target의 추적을 중지합니다.
    this.stop = function() {
        kakao.maps.event.removeListener(map, 'zoom_start', hideTracker);
        kakao.maps.event.removeListener(map, 'zoom_changed', tracking);
        kakao.maps.event.removeListener(map, 'center_changed', tracking);
        setVisible(false);
    };
}

export default mapMixins
</script>
