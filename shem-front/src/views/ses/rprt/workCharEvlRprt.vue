<template>
    <div class="cont_s">
        <!-- 검색조건 영역 -->
        <div style="display: inline-block; width:100%; text-align: center;">
            <ul >
                <li>
                    <span>시행 년도</span>
                    <select style="width:120px;" v-model="params.srvyEnfcYy" v-on:change="selectSrvyEnfYy">
                        <option value="PRE_FIVE_YEAR">최근 5년</option>
                        <option v-for="(item, idx) in codeList.srvyEnfcYyList" v-bind:key="idx" value="item.cdVal" v-text="item.cdNm"></option>
                        <!-- <option v-for="(item, idx) in codeList.srvyEnfcYyList" v-bind:key="idx" value="item.cdVal" v-text="item.cdNm"></option> -->
                    </select>
                </li>
                <li>
                    <span>설문 명</span>
                    <input type="text" v-model="params.srvyNm"/>
                </li>
                <li>
                    <span>부서 명</span>                    
                    <input type="text" v-model="params.orgId"/>
                </li>
                <li>
                    <span>이름</span>                    
                    <input type="text" v-model="params.empNm"/>
                </li>
                <li>
                    <span>사번</span>                    
                    <input type="text" v-model="params.empNo"/>
                </li>
            </ul>
        </div>
        <!-- 리스트 영역 -->
        <div>
            <div id="grid_list_wrapper">
                <table id="grid_list"></table>
                <div id="grid_pager"></div>
            </div>
        </div>
    </div>
</template>
<script>

import baseMixins   from '@/views/mixins/baseMixins.vue'
import moment       from  "moment"
import GridUtil     from '@/utils/jqGridUtil.js'

export default {
    mixins : [baseMixins],
    data() {
        return {
            params : {
                userId          : '' //사용자_ID
              , srvyEnfcYy      : '' //시행_년도  
              , srvyEnfcYyPerFr : '' //시행_년도_기간_FR
              , srvyEnfcYyPerTo : '' //시행_년도_기간_TO
              , srvyNm          : '' //설문_명
              , orgId           : '' //부서_명
              , empNm           : '' //사원_이름
              , empNo           : '' //사원_번호
            },
            codeList: {
                srvyEnfcYyList : [] //설문_시행_년
            }

        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initData();
            $this.initGrid();
        },
        initData: function()
        {
            let $this = this;
            $this.initCdList();
        },
        initCdList: function()
        {
            let $this = this;
            $this.getCurYrList(5,$this.codeList.srvyEnfcYyList);    
        },
        selectSrvyEnfYy: function()
        {
            let $this = this;
            
            if($this.params.srvyEnfcYy =='PRE_FIVE_YEAR')
            {
                var nowDate = new Date();
                $this.params.srvyEnfcYyPerFr = moment(nowDate).add(-5, "years").format('YYYY-MM-DD');
                $this.params.srvyEnfcYyPerTo = moment(nowDate).format('YYYY-MM-DD');
                $this.params.srvyEnfcYy = '';
            }else
            {
                $this.params.srvyEnfcYyPerFr = '' ; 
                $this.params.srvyEnfcYyPerTo = '' ;
            } 
        },
        initGrid: function()
        {
        	let $this = this;				
        	let colModels = [
                              {name: "srvyNo"         , index: "srvyNo"         , label: "설문 번호"	       } 
                            , {name: "trgtUserId"     , index: "trgtUserId"     , label: "대상 자 ID"          } 
                            , {name: "srvyRd"         , index: "srvyRd"         , label: "설문 회차"           } 
                            , {name: "srvyNm"         , index: "srvyNm"         , label: "설문 명"             } 
                            , {name: "srvyEnfcYy"     , index: "srvyEnfcYy"     , label: "설문 시행 년"        } 
                            , {name: "upprOrgId1"     , index: "upprOrgId1"     , label: "상위 부서 ID 1"      } 
                            , {name: "upprOrgId2"     , index: "upprOrgId2"     , label: "상위 부서 ID 2"      } 
                            , {name: "upprOrgId3"     , index: "upprOrgId3"     , label: "상위 부서 ID 3"      } 
                            , {name: "orgId"          , index: "orgId"          , label: "부서 ID"             } 
                            , {name: "empNm"          , index: "empNm"          , label: "사원 이름"           } 
                            , {name: "empNo"          , index: "empNo"          , label: "사원 번호"           } 
                            , {name: "jobDivCd"       , index: "jobDivCd"       , label: "직무 구분 코드"      } 
                            , {name: "levelNm"        , index: "levelNm"        , label: "직급 명"             } 
                            , {name: "titleNm"        , index: "titleNm"        , label: "직책 명"             } 
                            , {name: "pstnNm"         , index: "pstnNm"         , label: "직위 명"             } 
                            , {name: "cnsvPer"        , index: "cnsvPer"        , label: "근속 기간"           } 
                            , {name: "age"            , index: "age"            , label: "나이"                } 
                            , {name: "sex"            , index: "sex"            , label: "성별"                } 
                            , {name: "obsrVal"        , index: "obsrVal"        , label: "준수 값"             } 
                            , {name: "habiVal"        , index: "habiVal"        , label: "습관 값"             } 
                            , {name: "attnVal"        , index: "attnVal"        , label: "주의력 값"           } 
                            , {name: "safeKnowVal"    , index: "safeKnowVal"    , label: "안전 지식 값"        } 
                            , {name: "safeBhvrAvgVal" , index: "safeBhvrAvgVal" , label: "안전 행동 평균 값"    } 
                            , {name: "safeBhvrAvgGrad", index: "safeBhvrAvgGrad", label: "안전 행동 평균 등"    } 
                            , {name: "mstkVal"        , index: "mstkVal"        , label: "실수 값"             } 
                            , {name: "ofnsVal"        , index: "ofnsVal"        , label: "위반 값"             } 
                            , {name: "mtalConfVal"    , index: "mtalConfVal"    , label: "심적 갈등 값"         } 
                            , {name: "hlthPrblVal"    , index: "hlthPrblVal"    , label: "건강 문제 값"         } 
                            , {name: "iscrBhvrAvgVal" , index: "iscrBhvrAvgVal" , label: "불안전 행동 평균 값"   } 
                            , {name: "iscrBhvrAvgGrad", index: "iscrBhvrAvgGrad", label: "불안전 행동 평균 등급" } 
                            , {name: "brkBhvrVal"     , index: "brkBhvrVal"     , label: "이탈 행동 값"         } 
                            , {name: "safeKnlgVal"    , index: "safeKnlgVal"    , label: "안전 소양 값"         } 
                            , {name: "safeKnlgGrad"   , index: "safeKnlgGrad"   , label: "안전 소양 등급"       } 
                            , {name: "acdtExprDgrVal" , index: "acdtExprDgrVal" , label: "사고 경험 정도 값"    } 
                    //         {name: "dgemStndDetlPop" , index: "dgemStndDetlPop" , label: "상세정보보기", width: 50, align: "center",
                    // formatter: function(cellValue, options, rowObject) {
                    //     return '<input type="button" class="btn btn-xs btn-outline btn-success" onclick="dgemStndMng.regDgemStndDetlPop(\'' + rowObject.actDivCd + '\',\'' + rowObject.hbitStatCd + '\',\'' + rowObject.plcClssCd + '\',\'' + rowObject.tempStatCd + '\',\'' + rowObject.dgemStatCd + '\')" value="상세보기" data-toggle="modal" data-target="#dgemStndDetlPopup" />';
                    // }}
            ];
            $("#grid_list").jqGrid("GridUnload");
           	$("#grid_list").jqGrid($.extend(true, {}, GridUtil.commonGridOptions (),
            {
            	datatype : "local" 
              , mtype    : 'post'  
              , url      : '/ses/rprt/searchWorkCharRprtList.ss'
              , pager    : '#grid_pager'
			  , height   : 400     
              , colModel : colModels
              , onPaging : function(data)
                {
                    GridUtil.onPagingCommon(data, this, function(resultMap)
                    {
                        $this.params.currentPage  = resultMap.currentPage;
                        $this.params.rowCount     = resultMap.rowCount;
                        $this.params.currentIndex = resultMap.currentIndex;
                        $this.searchWorkCharRprtList(false);
                    })
                }
            }));
            GridUtil.resizeJqGridWidth("grid_list", "grid_list_wrapper");
        },
        searchWorkCharRprtList: function(isSearch)
        {
            let $this = this;
            let params = $.extend(true, {}, $this.params);

            if ( isSearch )
            {
                params.currentPage = 1;
                params.currentIndex = 0;
            }
            $("#grid_list").setGridParam(
                {
                    datatype    : "json"
                  , postData    : JSON.stringify(params)
                  , page        : 1
                  , loadComplete: function (response)

                    {
                        if ( response.rtnData.result == 0 )
                        {
                            $this.alert(['조회할 내용이 없습니다.', "info"]);
                        }
                    }
                }).trigger("reloadGrid");
        },

        //     $("#grid_list").jqGrid("GridUnload");
        //    	$("#grid_list").jqGrid($.extend(true, {}, GridUtil.commonGridOptions (),
        //     {
        //     	datatype : "local",
        //     	mtype    : 'post'  ,
        //         url      : '/ses/rprt/searchDgemList.ab',
        //         pager    : '#work_char_rprt_pager_list',
		// 		height   : 400     ,
        //         colModel : colModels,
        //         onPaging : function(data)
        //         {
        //             GridUtil.onPagingCommon(data, this, function(resultMap)
        //             {
        //                 $this.params.currentPage  = resultMap.currentPage;
        //                 $this.params.rowCount      = resultMap.rowCount;
        //                 $this.params.currentIndex = resultMap.currentIndex;
        //                 $this.searchDgemList(false);
        //             })
        //         }
        //     }));
        //     GridUtil.resizeJqGridWidth("work_char_rprt_list", "work_char_rprt_list_wrapper");
        // },

    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>
<style scoped>
ul{
    padding: 2% 0% 0% 17%;
}
li{
    float:left;
    margin-right:2%;
}
li span {
    margin-right:5px;
}
</style>