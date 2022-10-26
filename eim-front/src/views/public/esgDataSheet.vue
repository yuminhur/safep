<script>
/**
 * 동국제강 홈페이지 > ESG Data Sheet
 */

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import Checkbox from 'primevue/checkbox';
import DataTable from 'primevue/datatable';
import Row from 'primevue/row';
import ColumnGroup from 'primevue/columngroup';
import Column from 'primevue/column';
import Button from 'primevue/button';
import Panel from 'primevue/panel';
import { WebUtil } from '@/utils/webUtil';

export default {
	components: {
		InputText,
		Dropdown,
		DataTable,
		Column,
		Button,
		ColumnGroup,
		Row,
		Checkbox,
		Panel,
	},
	data() {
		return {
			years: ['2019', '2020', '2021'],
			YEARS: [
				{
					field: 'data_2019',
					header: '2019',
				},
				{
					field: 'data_2020',
					header: '2020',
				},
				{
					field: 'data_2021',
					header: '2021',
				},
			],
			searchParam: {
				indexNm: '',
			},
			categories: [],
			categorySeq: null,
			keyIssues: [],
			keyIssueSeq: null,
			list: [],
			noDataBase: '',
		};
	},
	computed: {
		newList() {
			return this.list.filter((o) => o.crud === 'I');
		},
	},
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			this.unitCodeCds = await this.getCommonCodes('UNIT');
			await this.getList();
		},
		// 목록 조회
		async getList() {
			await this.getIndices();
			await this.getIndexYears();
		},
		// 단위 공통코드 조회
		async getUnitCodeCds() {
			const p = {
				parentCodeId: 'UNIT',
			};
			await this.doPost('/sys/code/getCodeList.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.unitCodeCds = response.data.rtnData.list;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 인덱스 목록 조회
		async getIndices() {
			const p = {
				userYn: 'Y',
				delYn: 'N',
			};
			await this.doPost('/esg/getIndices.eim', p).then(
				(response) => {
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((item) => {
								item.crud = 'U';
								this.years.forEach((year) => {
									item['data_' + year] = null;
								});
							});
							this.list = list;
						} else {
							this.noDataBase = '조회된 데이터가 없습니다.';
						}
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 연도별 데이터 조회
		async getIndexYears() {
			const p = {
				indexSeqs: this.list.map((o) => o.indexSeq),
				years: this.years,
			};
			await this.doPost('/esg/getIndexYears.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const yearList = response.data.rtnData.list;
						this.list.forEach((o) => {
							const list2 = yearList.filter((y) => y.indexSeq === o.indexSeq);
							this.years.forEach((year) => {
								const data = list2.find((y) => y.year === year);
								o['data_' + year] = data?.dataText ?? '';
							});
						});
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 저장
		async saveIndexData() {
			// const b = this.validateForm();
			// if (!b) {
			// 	return false;
			// }

			this.list.forEach((o) => {
				if (o.crud === 'U') o.userId = this.userId;
			});

			const param = {
				list: this.list,
				years: this.years,
			};
			await this.doPost('/esg/saveIndexData.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getList();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					this.alert(error.response.data.rtnMsg);
				},
			);
		},
		// 유효성 체크
		validateForm() {
			const b = this.list.some((row, i) => {
				if (row.indexNm.trim() === '') {
					this.alert(i + 1 + ' 번째 행 인덱스명을 입력해 주세요.');
					return true;
				}
			});
			return !b;
		},
		onChangeDataType(row) {
			this.years.forEach((y) => {
				switch (row.data.dataType) {
					case 'TXT':
						row.data['data_' + y] = '';
						break;
					case 'NUM':
						row.data['data_' + y] = null;
						break;
					case 'CHK':
						row.data['data_' + y] = 'N';
						break;
					case 'NON':
						row.data['data_' + y] = null;
						break;
				}
			});
		},
	},
};
</script>

<template>
	<div class="conts02">
		<div class="main_title">
			<h3>동국제강 ESG Data</h3>
			<p>
				ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG
				경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로
				입증해야 합니다.<br />체계적이고 투명한 동국제강 ESG Data 관리를 위해
				ESG Data 시스템을 시작합니다.
			</p>
		</div>

		<div class="pn_border_box">
			<!-- 일반 -->
			<Panel header="일반" :toggleable="true" :collapsed="true">
				<template #icons>
					<!-- <button class="hide_btn">보기</button>-->
				</template>
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 230px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">EA</td>
								<td class="align_right">1234567</td>
								<td class="align_right">1234567</td>
								<td class="align_right">1234567</td>
								<td class="align_center files_btn">
									<a href="#" title="파일다운로드">
										<i class="pi pi-file"></i>
									</a>
								</td>
								<td class="align_center link_btn">
									<a href="#" title="링크바로가기">
										<img
											src="../../static/img/custom/link_btn.png"
											alt="linkicon"
										/>
									</a>
								</td>
							</tr>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">&check;</td>
								<td class="align_center">&check;</td>
								<td class="align_right">&check;</td>
								<td class="align_right">&check;</td>
								<td class="align_right">&check;</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">&check;</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 환경 -->
			<Panel header="환경" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 인권보호 -->
			<Panel header="인권보호" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 노동/인적자원개발 -->
			<Panel header="노동/인적자원개발" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 다양성 및 포용성 -->
			<Panel header="다양성 및 포용성" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 안전 및 보건 -->
			<Panel header="안전 및 보건" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 준법경영 -->
			<Panel header="준법경영" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 정보보호 -->
			<Panel header="정보보호" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 사회공헌 및 지역사회 소통 -->
			<Panel
				header="사회공헌 및 지역사회 소통"
				:toggleable="true"
				:collapsed="true"
			>
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 윤리경영 -->
			<Panel header="윤리경영" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 공급망 -->
			<Panel header="공급망" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 경영권 안정성 -->
			<Panel header="경영권 안정성" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 주주권리보호 -->
			<Panel header="주주권리보호" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 이사회 -->
			<Panel header="이사회" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 감사 -->
			<Panel header="감사" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>

			<!-- 조세회계 -->
			<Panel header="조세회계" :toggleable="true" :collapsed="true">
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 200px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>

						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left index_btn">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">기업지배구조헌장 공개</td>
								<td class="align_left">
									투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한
									기업활동에 대한 기업의 의지를 담은 기본적인 준칙
								</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 정보공개</td>
								<td class="align_left">지속가능경영보고서 공개</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">ESG 총괄조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>

							<tr>
								<td class="align_left">ESG 전담조직</td>
								<td class="align_left">윤리경영 전담조직</td>
								<td class="align_left">-</td>
								<td class="align_center">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_right">-</td>
								<td class="align_center"></td>
								<td class="align_center"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</Panel>
		</div>
	</div>
</template>
