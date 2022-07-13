<template>
    <div class="row">
        <div class="col-l2 mb-4">
            <div class="card shadow mb-4">
                <div class="card-body">
                    <div class="card border-left-primary shadow mb-3 h-100 py-2" v-for="(child, idx) in children" :key="child.stdtNo" @click="gotoSafeMain(child.stdtNo)">
                        <div class="card-body">
                            <div class="row no-gutters align-items-center">
                                <div class="col-6">
                                    <div class="h5 mb-0 font-weight-bold text-gray-800">
                                        {{child.stdtNm}} ({{child.age}}세 {{child.sexNm}})
                                    </div>
                                    <div class="text-xs font-weight-bold text-primary text-uppercase mb-1">
                                        {{child.eorgNm}}
                                    </div>
                                    <div class="text-xs font-weight-bold text-primary text-uppercase mb-1">
                                        현위치
                                    </div>
                                    <div class="text-xs font-weight-bold text-primary text-uppercase mb-1">
                                        {{child.locNm}}
                                    </div>
                                </div>
                                <div class="col-6">
                                    <DoughnutChart
                                        :title="child.dgemStatNm"
                                        :chartdata="child.data"
                                        :ref="'refDoughnutChart' + idx">
                                    </DoughnutChart>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>

import router from '@/router'
import baseMixins from '@/views/common/mixins/baseMixins.vue'
import DoughnutChart from '@/components/chart/doughnutChart.vue'
import { SessionUtil } from '@/utils/sessionUtil.js'

export default {
    mixins: [baseMixins],
    components: {DoughnutChart},
    data: function() {
		return {
            params: {

            },
            children: []
        }
    },
    methods: {
        init: function() {
            let $this = this;
            let children = SessionUtil.getChildren();
            if ( !!children && children.length === 1 ) {
                $this.gotoSafeMain(children[0].stdtNo);
            } else {
                $this.searchChildrenInfo();
            }
        },
        searchChildrenInfo: function() {
            
            let $this = this;
            $this.children = [];
            const params = {

            };

            $this.doPost({
                url: '/chld/main/searchChildrenInfo.ab',
                param: params,
                success: function(response) {
                    _.forEach(response.rtnData, function(child) {
                        child.data = {
                            labels : ['위험감정지수', ''],
                            datasets: [{
                                data: [child.dgemIdx, (100 - child.dgemIdx)],
                                backgroundColor: [$this.getColorByDgemStat(child.dgemStatCd), '#FFFFFF']
                            }],
                            doughnutLabel: {
                                text: child.dgemIdx,
                                color: $this.getColorByDgemStat(child.dgemStatCd),
                                font: {
                                    size: '20',
                                    family: 'Arial, Helvetica, sans-serif',
                                    weight: 'bold'
                                }
                            }
                        }
                        $this.children.push(child);
                    });
                },
                error: function(msg) {
                    $this.alert(msg);
                }
            });
        },
        getColorByDgemStat: function(dgemStatCd) {
            if ( dgemStatCd === 'NORM' ) {          // 정상
                return '#1cc88a';
            } else if ( dgemStatCd === 'CHK' ) {    // 정상(유의)
                return '#4e73df';
            } else if ( dgemStatCd === 'WARN' ) {   // 주의요망
                return '#f6c23e';
            } else if ( dgemStatCd === 'PDNGR' ) {  // 위험 가능성
                return '#fd7e14';
            } else if ( dgemStatCd === 'DNGR' ) {   // 위험
                return '#e74a3b';
            }
        },
        gotoSafeMain: function(stdtNo) {
            this.emitter.emit('onSelectedChild', stdtNo);
            router.push({
                name: 'safeMain'
            })
        }
    },
   
    mounted: function() {
        let $this = this;
        $this.hideChildren();
        $this.init();
    }   
}
</script>
