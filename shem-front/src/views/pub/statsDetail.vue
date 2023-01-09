<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import ProposalDetailPopup from '@/views/sps/prps/popup/ProposalDetailPopup';
import ProposalActionEditPopup from '@/views/sps/prps/popup/ProposalActionEditPopup';
import ProposalActionDetailPopup from '@/views/sps/prps/popup/ProposalActionDetailPopup';

import DataTable from 'primevue/datatable'
import Row from 'primevue/row'
import ColumnGroup from 'primevue/columngroup'
import Column from 'primevue/column'

export default {
	components: {
		ProposalDetailPopup,
		ProposalActionEditPopup,
		ProposalActionDetailPopup,
        Column, ColumnGroup, Row, DataTable
	},
	data() {
		const now = new Date();
		return {
			ui: {
				places2Options: [],
				isDetailPopupOpen: false, // 신고 내용 상세팝업
				isActionEditPopupOpen: false, // 조치 내용 입력 팝업
				isActionEditPopupOpenWithUpdateMode: false, // 조치 내용 입력 팝업(수정 모드)
				isActionDetailPopupOpen: false, // 조치 내용 상세 팝업
				totalCount: 0,
				status: {},
			},
			list: [],
			searchParam: {
				listType: 'ALL',
				page: 1,
				size: 20,
				prpsTypeCd: 'ALL',
				place1Cd: null,
				place2Cd: 'ALL',
				title: '',
				startDt: new Date(now.setMonth(now.getMonth() - 1)),
				endDt: new Date(),
				actionOrgNm: null,
				stepCd: 'ALL',
			},
			commonCode: {
				prpsTypeCdList: [], // 신고유형
				place1CdList: [], // 장소
				place2CdList: [], // 라인
				prpsStepCdList: [], // 라인
			},
			popup: {
				proposalSeq: null,
			},
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		// 로그인 유저가 본사 안전환경기획팀인지 여부
		isSafetyEnvHeadTeam() {
			return this.userInfo.isSafetyEnvHeadTeam;
		},
	},
	watch: {
		'searchParam.place1Cd'(cd) {
			if (cd !== 'ALL') {
				this.ui.places2Options = this.commonCode.place2CdList.filter((o) => {
					return o.cdVal === 'ALL' || o.filtVal1 === cd;
				});
			} else {
				this.ui.places2Options = [...this.commonCode.place2CdList];
			}
			this.searchParam.place2Cd = this.ui.places2Options[0].cdVal;
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			await this.initCodeList();
			await this.initData();

			await this.getList();
		},
		async initCodeList() {
			await Promise.all([
				this.getCmonCdList(
					'PRPS_TYPE_CD',
					this.commonCode.prpsTypeCdList,
					null,
					'ALL',
				),
				this.getCmonCdList(
					'PLACE1_CD',
					this.commonCode.place1CdList,
					null,
					'ALL',
				),
				this.getCmonCdList(
					'PLACE2_CD',
					this.commonCode.place2CdList,
					null,
					'ALL',
				),
				this.getCmonCdList(
					'PRPS_STEP_CD',
					this.commonCode.prpsStepCdList,
					() => {
						if (this.userInfo.isSafetyEnvHeadTeam) {
							this.commonCode.prpsStepCdList.push({
								cdNm: '신고철회',
								cdVal: '90',
							});
							this.commonCode.prpsStepCdList.push({
								cdNm: '미승인',
								cdVal: '91',
							});
						}
					},
					'ALL',
				),
			]);
		},
		async initData() {
			this.searchParam.place1Cd = this.userInfo.prpsPlace1Cd;
			this.searchParam.size = this.paging.rowCount;
		},
		// 목록 조회
		async getList(page = 1) {
			this.searchParam.page = page;
			const p = {
				...this.searchParam,
				// 본사 안전환경기획팀일 경우 미승인건도 표시
				isSafetyEnvHeadTeam: this.isSafetyEnvHeadTeam,
				stepCd:
					this.searchParam.stepCd === 'ALL' ? null : this.searchParam.stepCd,
				prpsTypeCd:
					this.searchParam.prpsTypeCd === 'ALL'
						? null
						: this.searchParam.prpsTypeCd,
				place1Cd:
					this.searchParam.place1Cd === 'ALL'
						? null
						: this.searchParam.place1Cd,
				place2Cd:
					this.searchParam.place2Cd === 'ALL'
						? null
						: this.searchParam.place2Cd,
				startDt: this.getDateFormat(this.searchParam.startDt),
				endDt: this.getDateFormat(this.searchParam.endDt),
			};
			await this.doPost('/sps/api/proposal/getList.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.list = response.data.rtnData.resultList;
						this.ui.totalCount = response.data.totalCount;
						if (response.data.rtnData.resultList.length) {
							this.noDataBase = '';
						} else {
							this.noDataBase = '조회된 데이터가 없습니다.';
						}
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 페이징
		onPage(event) {
			console.log(event);
			this.searchParam.size = event.rows;
			this.getList(event.page + 1);
		},
		// 상세팝업 열기
		openDetailPopup(data) {
			// console.log('openDetailPopup', data);
			this.popup.proposalSeq = data.proposalSeq;

			if (data.statusCd >= '0200' && data.statusCd < '0400') {
				this.ui.isDetailPopupOpen = true;
			} else if (data.statusCd >= '0400' && data.statusCd < '0500') {
				this.ui.isActionEditPopupOpen = true;
			} else if (data.statusCd >= '0500' && data.statusCd <= '0700') {
				this.ui.isActionDetailPopupOpen = true;
			} else {
				this.ui.isDetailPopupOpen = true;
			}
		},
	},
};
</script>




<template>
	<div class="w1800 center">

		<div class="statsdetail_wrap">

			<div class="left">
				<div class="border_box">
					<div class="tit_d">담당 부서별 진행현황 (인천공장)</div>
					
					<PDataTable
                        ref="table"
                        v-model:rows="searchParam.size"
                        :value="list"
                        :paginator="true"
                        :rows-per-page-options="paging.rowsPerPageOptions"
                        responsive-layout="scroll"
                        :scrollable="true"
                        scroll-height="flex"
                        :lazy="true"
                        :total-records="ui.totalCount"
                        :resizable-columns="true"
                        :row-hover="true"
                        @page="onPage"
						style="height:calc(100vh - 310px)"
                    >
                        <PColumnGroup type="header">
                            <PRow>
                                <PColumn header="부서" style="width: 30%" />
                                <PColumn header="접수" style="width: 17.5%" />
                                <PColumn header="조치" style="width: 17.5%" />
                                <PColumn header="완료" style="width: 17.5%" />
                                <PColumn header="개선율" style="width: 17.5%" />
                            </PRow>
                        </PColumnGroup>

                        <PColumn style="width: 30%">
                            <template #body>
                                봉강생산팀
                            </template>
                        </PColumn>
                        <PColumn style="width: 17.5%">
                            <template #body>
                                10
                            </template>
                        </PColumn>
						<PColumn style="width: 17.5%">
                            <template #body>
                                3
                            </template>
                        </PColumn>
						<PColumn style="width: 17.5%">
                            <template #body>
                                40
                            </template>
                        </PColumn>
						<PColumn style="width: 17.5%">
                            <template #body>
                                30%
                            </template>
                        </PColumn>
                        <template #empty>
                            <div
                                class="nodata_alret"
                                style="background-color: #fff; margin-top: 20px"
                            >
                                {{ paging.noData }}
                            </div>
                        </template>
                    </PDataTable>
				</div>
			</div>


			<div class="right">
                <div class="border_box" style="margin-bottom: 13px">
					<ul class="search_list prpsstat">
                        <li>
                            <span class="dot_text">진행상태</span><br />
                            <PDropdown
                                v-model="searchParam.stepCd"
                                :options="commonCode.prpsStepCdList"
                                option-label="cdNm"
                                option-value="cdVal"
                                placeholder="진행상태"
                            />
                        </li>
                        <li style="width: 200px">
                            <span class="dot_text">제목</span><br />
                            <PInputText
                                v-model="searchParam.title"
                                type="text"
                                placeholder="제목"
                            />
                        </li>
                        <li>
                            <span class="dot_text">라인</span><br />
                            <PDropdown
                                v-model="searchParam.place2Cd"
                                :options="ui.places2Options"
                                option-label="cdNm"
                                option-value="cdVal"
                                placeholder="라인"
                            />
                        </li>
                        <li>
                            <span class="dot_text">신고유형</span><br />
                            <PDropdown
                                v-model="searchParam.prpsTypeCd"
                                :options="commonCode.prpsTypeCdList"
                                option-label="cdNm"
                                option-value="cdVal"
                                placeholder="신고유형"
                            />
                        </li>
                        <li>
                            <span class="dot_text">조치부서</span><br />
                            <PInputText
                                v-model="searchParam.actionOrgNm"
                                type="text"
                                placeholder="조치부서"
                            />
                        </li>
                        <li>
                            <span class="dot_text">등록일자</span><br />
                            <PCalendar
                                v-model="searchParam.startDt"
                                class="period"
                                date-format="yy-mm-dd"
                                selection-mode="single"
                                :max-date="searchParam.endDt"
                                placeholder="신고등록일자(From)"
                            />
                        </li>
                        <li>
                            <PCalendar
                                v-model="searchParam.endDt"
                                class="period"
                                date-format="yy-mm-dd"
                                selection-mode="single"
                                :min-date="searchParam.startDt"
                                placeholder="신고등록일자(To)"
                                style="margin-top: 29px"
                            />
                        </li>
                        <li>
                            <PButton
                                label="검색"
                                class="p-button-sm search_btn"
                                @click="getList()"
                            />
                        </li>
                    </ul>
				</div>

                <div class="border_box">
                    <!--해당 사업장 데이터만 노출-->
					<PDataTable
                        ref="table"
                        v-model:rows="searchParam.size"
                        :value="list"
                        data-key="proposalSeq"
                        :paginator="true"
                        :rows-per-page-options="paging.rowsPerPageOptions"
                        responsive-layout="scroll"
                        :scrollable="true"
                        scroll-height="flex"
                        :lazy="true"
                        :total-records="ui.totalCount"
                        :resizable-columns="true"
                        :row-hover="true"
                        @page="onPage"
                    >
                        <template #header>
                            <div class="excel_btn" style="float: right">
                                <PButton
                                    v-if="1 === 2"
                                    label="Excel download"
                                    icon="pi pi-file-excel"
                                />
                            </div>
                        </template>
                        <PColumnGroup type="header">
                            <PRow>
                                <PColumn header="번호" style="width: 3.5%" />
                                <PColumn header="등록일자" style="width: 7%" />
                                <PColumn header="진행상태" style="width: 5.3%" />
                                <PColumn header="신고유형" style="width: 5.3%" />
                                <PColumn header="신고자" style="width: 6%" />
                                <PColumn header="장소" style="width: 6%" />
                                <PColumn header="라인/상세장소" style="width: 17%" />
                                <PColumn header="제목" style="width: 28.6%" />
                                <PColumn header="조치부서" style="width: 8.3%" />
                                <PColumn header="조치자" style="width: 6%" />
                                <PColumn header="조치일자" style="width: 7%" />
                            </PRow>
                        </PColumnGroup>

                        <PColumn field="proposalSeq" style="width: 3.55%" />
                        <PColumn field="regDt" style="width: 6.98%" />
                        <PColumn style="width: 5.29%">
                            <template #body="{ data }">
                                {{ data.stepNm ?? data.statusNm }}
                            </template>
                        </PColumn>
                        <PColumn field="prpsTypeNm" style="width: 5.3%" />
                        <PColumn field="userNm" style="width: 6%" />
                        <PColumn field="place1Nm" style="width: 6.01%" />
                        <PColumn
                            style="
                                width: 17.01%;
                                align-items: baseline;
                                text-overflow: ellipsis;
                                display: block;
                                text-align: left;
                            "
                        >
                            <template #body="{ data }"
                                >{{ data.place2Nm }} / {{ data.placeDetail }}
                            </template>
                        </PColumn>
                        <PColumn
                            style="
                                width: 28.59%;
                                font-weight: bold;
                                text-decoration: underline;
                                align-items: baseline;
                                text-overflow: ellipsis;
                                display: block;
                                text-align: left;
                            "
                        >
                            <template #body="{ data }">
                                <a href="#none" @click.prevent="openDetailPopup(data)">
                                    {{ data.title }}
                                </a>
                            </template>
                        </PColumn>
                        <PColumn field="actionOrgNm" style="width: 8.3%" />
                        <PColumn field="actionUserNm" style="width: 6%" />
                        <PColumn field="actionDt" style="width: 6.93%" />
                        <template #empty>
                            <div
                                class="nodata_alret"
                                style="background-color: #fff; margin-top: 20px"
                            >
                                {{ paging.noData }}
                            </div>
                        </template>
                    </PDataTable>
				</div>
			</div>

		</div>



	</div>
</template>
