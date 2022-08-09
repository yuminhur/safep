import { WebUtil } from '@/utils/webUtil.js'
import { SessionUtil } from '@/utils/sessionUtil.js'
import router from '@/router'

export const GridUtil = {

    commonGridOptions: function(rowNumParam, loadonceParam) {
        var rowNum = 30;
        var loadonce = false;
        if(rowNumParam) {
            rowNum = rowNumParam;
        }

        if(loadonceParam) {
            loadonce = loadonceParam;
        }

        var token = SessionUtil.getToken();
        if ( WebUtil.isNull(token) ) {
            router.go({name: 'login'})
        }
        
        return {
            ajaxGridOptions: { contentType: "application/json;charset=UTF-8" },
            datatype: "json",
            height: 455,
            autowidth: true,
            shrinkToFit: true,
            autoencode: false,
            rowNum: rowNum,
            rowList: [30, 50, 100, 300 ],
            //recordtext: "View {0} ~ {1} of {2}",
            recordtext: '총 {2} 중 {0} - {1} 보기',
            page: 0,
            // 정상 Server Response 일 경우 아래 옵션을 처리해야 jqgrid 내부에서 Model Mapping 일 정상 처리됨.
            jsonReader: {
                root: 'rtnData.result',
                records: 'totalCount',
                total: function (obj) {
                    var totalPage = 0;
                    if(obj) {
                        totalPage = Math.ceil(obj.totalCount / obj.rowCount);
                    }
                    if(obj.totalCount > 0)
                        return totalPage
                },
                page: 'currentPage'
            },
            loadui: 'disable',
            loadBeforeSend: function(jqXHR) {
                jqXHR.setRequestHeader("Authorization", "Bearer " + token);
            },
            beforeRequest: function() {
    //        	$(this).jqGrid('getGridParam', 'url')
                startTime = new Date().getTime();
                // console.log('startTime : ' + (startTime)/1000);
                if ($(this).jqGrid("getGridParam", "datatype") == "json") {
                    if (spinner == null) {
                        spinner = new Spinner(spinnerOpts).spin(spinner_div);
                    } else {
                        spinner.spin(spinner_div);
                    }
                }
            },
            loadComplete: function(response) {
                if ( !!response.rtnCd && response.rtnCd != '00' ) {
                    Swal.alert([response.rtnMsg, 'info']);
                }
            },
            // Server Exception Handling
            loadError: function(xhr, status, error) {
                spinner.stop(spinner_div);
                ajaxErrorHandle(xhr);
            },
            cmTemplate: {sortable: false},
            pager: "#pager_list",
            viewrecords: true,
            hidegrid: false,
            loadonce: loadonce,
            gridview: true,	// true 설정 시 grid 속도 3~5배 향상됨. 단, treeGrid, subGrid 또는 afterInsertRow 이벤트를 사용할 수 없습니다.
        }
    },

    commonEditGridOptions: function(rowNumParam, loadonceParam) {
        var rowNum = 30;
        var loadonce = false;
        if(rowNumParam) {
            rowNum = rowNumParam;
        }

        if(loadonceParam) {
            loadonce = loadonceParam;
        }

        var token = SessionUtil.getToken();
        if ( WebUtil.isNull(token) ) {
            router.go({name: 'login'})
        }

        return {
            ajaxGridOptions: { contentType: "application/json;charset=UTF-8" },
            datatype: "local",
            height: 455,
            autowidth: true,
            shrinkToFit: true,
            cellEdit : true,
            cellsubmit : "clientArray",
            autoencode: false,
            rowNum: rowNum,
            rowList: [30, 50, 100, 300 ],
            //recordtext: "View {0} ~ {1} of {2}",
            recordtext: '총 {2} 중 {0} - {1} 보기',
            page: 0,
            // 정상 Server Response 일 경우 아래 옵션을 처리해야 jqgrid 내부에서 Model Mapping 일 정상 처리됨.
            jsonReader: {
                root: 'rtnData.result',
                records: 'totalCount',
                total: function (obj) {
                    var totalPage = 0;
                    if(obj) {
                        totalPage = Math.ceil(obj.totalCount / obj.rowCount);
                    }
                    if(obj.totalCount > 0)
                        return totalPage
                },
                page: 'currentPage'
            },
            loadui: 'disable',
            loadBeforeSend: function(jqXHR) {
                jqXHR.setRequestHeader("Authorization", "Bearer " + token);
            },
            beforeRequest: function() {
    //        	$(this).jqGrid('getGridParam', 'url')
                startTime = new Date().getTime();
                // console.log('startTime : ' + (startTime)/1000);
                if ($(this).jqGrid("getGridParam", "datatype") == "json") {
                    if (spinner == null) {
                        spinner = new Spinner(spinnerOpts).spin(spinner_div);
                    } else {
                        spinner.spin(spinner_div);
                    }
                }
            },
            loadComplete: function(response) {
                if ( !!response.rtnCd && response.rtnCd != '00' ) {
                    Swal.alert([response.rtnMsg, 'info']);
                }
            },
            // Server Exception Handling
            loadError: function(xhr, status, error) {
                spinner.stop(spinner_div);
                ajaxErrorHandle(xhr);
            },
            cmTemplate: {sortable: false},
            pager: "#pager_list",
            viewrecords: true,
            hidegrid: false,
            loadonce: loadonce,
            gridview: true,	// true 설정 시 grid 속도 3~5배 향상됨. 단, treeGrid, subGrid 또는 afterInsertRow 이벤트를 사용할 수 없습니다.
        }
    },

    commonGridScrollOptions: function(rowNumParam, loadonceParam) {
        var rowNum = 30;
        var loadonce = false;
        if(rowNumParam) {
            rowNum = rowNumParam;
        }

        if(loadonceParam) {
            loadonce = loadonceParam;
        }

        return {
            datatype: "json",
            height: 400,
            autowidth: true,
            shrinkToFit: true,
            autoencode: false,
            rowNum: rowNum,
            rowList: [ 30, 50, 100, 300 ],
            recordtext: $.t('common.page.recordtext', {0:'{0}', 1:'{1}', 2:'{2}'}),
            page: 0,
            scroll: true,
            // 정상 Server Response 일 경우 아래 옵션을 처리해야 jqgrid 내부에서 Model Mapping 일 정상 처리됨.
            jsonReader: {
                records: function(obj) {
                    console.log(obj);
                    var obj_rows = obj.rows.length;
                    var rowNum = Number(grid.jqGrid("getGridParam", "rowNum"));
                    
                    if (obj_rows == rowNum)
                    {
                        obj_rows += 1;
                    }
                    
                    return (Number(obj.page) - 1) * rowNum + obj_rows;
                },
                total: function (obj) {
                    console.log(obj);
                    var totalPage = 0;
                    if(obj.rtnData) {
                        totalPage = Math.ceil(obj.rtnData.totalCount / obj.rtnData.rowCount);
                    }

                    if(obj.rtnData.totalCount > 0)
                        return totalPage
                },
                repeatitems: false
            },
            loadui: 'disable',
            beforeRequest: function() {
                startTime = new Date().getTime();
                // console.log('startTime : ' + (startTime)/1000);
                if ($(this).jqGrid("getGridParam", "datatype") == "json") {
                    if (spinner == null) {
                        spinner = new Spinner(spinnerOpts).spin(spinner_div);
                    } else {
                        spinner.spin(spinner_div);
                    }
                }
            },
            loadComplete: function() {
                // spinner.stop(spinner_div);
            },
            // Server Exception Handling
            loadError: function(xhr, status, error) {
                spinner.stop(spinner_div);
                ajaxErrorHandle(xhr);
            },
            cmTemplate: {sortable: false},
            pager: "#pager_list",
            viewrecords: true,
            hidegrid: false,
            loadonce: loadonce,
            gridview: true,	// true 설정 시 grid 속도 3~5배 향상됨. 단, treeGrid, subGrid 또는 afterInsertRow 이벤트를 사용할 수 없습니다.
        }
    },

    /**
     * 그리드 데이터를 얻는다 (multiselect + cellEdit)
     * @param gridObj
     * @param 신규/변경/삭제의 데이터만 넘긴다
     * @returns {Array}
     */
    commonGridGetDataNew: function(gridObj) {
        var arr = [];

        this.commonGridCancelEdit(gridObj);

        var arrChg = gridObj.jqGrid('getRowData');

        for (var ix = 0, _max = arrChg.length ; ix < _max ; ix ++)
        {
            var data = arrChg[ix];
            var crud = data.crud;

            if(crud == "D" ||  crud == "U" ||  crud == "C"){
                arr.push(data);
            }
        }
        return arr;
    },


    /**
     * 셀 변경모드 취소
     * @param gridObj
     * @returns
     */
    commonGridCancelEdit: function(gridObj) {
        if (gridObj.jqGrid("getGridParam", "cellEdit") == true)
        {
            var rowId = gridObj.jqGrid("getGridParam", "selrow");

            if (rowId)
            {
                var colModel = gridObj.jqGrid("getGridParam", "colModel");
                var iRow = gridObj.jqGrid("getInd", rowId);

                for (var ix = 0, _max = colModel.length ; ix < _max ; ix++ )
                {
                    if (gridObj.find("tr#" + rowId).find("td:eq(" + (ix + 1) + ")").hasClass("edit-cell") == true)
                    {
                        gridObj.jqGrid("saveCell", iRow, ix + 1);
                    }
                }
            }
        }

        return gridObj;
    },

    /**
     * totalCount
     * endPage
     * rowCount
     * currentPage
     */
    onPagingCommon: function(pageData, gridObj, callback) {
        var currentPage = $(gridObj).getGridParam("page");
        var endPage = $(gridObj).getGridParam("lastpage");
        var rowCount = $(gridObj).getGridParam("rowNum");
        var pager = $(gridObj).getGridParam("pager");
        var currentIndex = 0;
    
        if(pageData == "user") {
            var num = $(pager + " .ui-pg-input").val().replace(/[^0-9]/g, '');
            if(num != 0 && num <= endPage) {
                currentPage = Number(num.replace(/^[0]+/g, ''));
            }
        } else if(pageData.startsWith('first_')) {
            currentPage = 1;
        } else if(pageData.startsWith('prev_')) {
            if(currentPage > 1) currentPage -= 1;
        } else if(pageData.startsWith('next_')) {
            if(currentPage < endPage) currentPage += 1;
        } else if(pageData.startsWith('last_')) {
            currentPage = endPage;
        } else if(pageData == "records") {
            rowCount = $(pager + " .ui-pg-selbox").val();
            currentPage = 1;
        }
        currentIndex = (currentPage - 1) * rowCount;
        var result = {"endPage": endPage, "currentPage": currentPage, "rowCount": rowCount, "currentIndex": currentIndex};
        callback(result);
    },
    /**
     * Function for resize the grid according to the width of the resized window
     * @param string grid_id - jqGrid id used in current page
     * @param string div_id - parent div_id according to whom it will need to resize
     * @param string width - width of the grid that has been set during initialize the grid setup
     * @returns void
     */
    resizeJqGridWidth: function(grid_id, div_id, width, shrinkToFit) {
        if (typeof(shrinkToFit) === 'undefined') {
            shrinkToFit = true;
        }
        $(window).bind('resize', function() {
            $('#' + grid_id).setGridWidth(width, shrinkToFit); //Back to original width
            $('#' + grid_id).setGridWidth($('#' + div_id).width(), shrinkToFit); //Resized to new width as per window
        }).trigger('resize');
    }
}