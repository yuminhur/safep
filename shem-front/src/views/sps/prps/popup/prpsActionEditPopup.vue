<!-- 처리 내용 입력 팝업 -->

<script>
import PrpsstatTreePopup from '@/views/sps/prps/popup/prpsstatTreePopup.vue';

export default {
	components: { PrpsstatTreePopup },
	props: {
		item: null,
	},
	data() {
		return {
			ui: {
				isOrgPopupOpen: false,
			},
			uploadedFiles: [],
			files: [],
			totalSize: 0,
			totalSizePercent: 0,
		};
	},
	emits: ['close'],
	mounted() {
		console.log(this.item);
	},
	methods: {
		close() {
			this.$emit('close');
		},
		onRemoveTemplatingFile(file, onFileRemove, index) {
			onFileRemove(index);
			this.totalSize -= parseInt(this.formatSize(file.size));
			this.totalSizePercent = this.totalSize / 10;
		},
		onClearTemplatingUpload(clear) {
			clear();
			this.totalSize = 0;
			this.totalSizePercent = 0;
		},
		onSelectedFiles(event) {
			this.files = event.files;
			this.files.forEach((file) => {
				this.totalSize += parseInt(this.formatSize(file.size));
			});
			console.log(this.files);
		},
		onAdvancedUpload() {
			this.$toast.add({
				severity: 'info',
				summary: 'Success',
				detail: 'File Uploaded',
				life: 3000,
			});
		},
		uploadEvent(callback) {
			this.totalSizePercent = this.totalSize / 10;
			callback();
		},
		onTemplatedUpload() {
			this.totalSize = 0;
			this.totalSizePercent = 0;
			this.$toast.add({
				severity: 'info',
				summary: 'Success',
				detail: 'File Uploaded',
				life: 3000,
			});
		},
		onUpload() {
			this.$toast.add({
				severity: 'info',
				summary: 'Success',
				detail: 'File Uploaded',
				life: 3000,
			});
		},
		formatSize(bytes) {
			if (bytes === 0) {
				return '0 B';
			}

			let k = 1000,
				dm = 3,
				sizes = ['B', 'KB', 'MB', 'GB', 'TB', 'PB', 'EB', 'ZB', 'YB'],
				i = Math.floor(Math.log(bytes) / Math.log(k));

			return parseFloat((bytes / Math.pow(k, i)).toFixed(dm)) + ' ' + sizes[i];
		},
	},
};
</script>

<template>
	<div class="popup_wrap prpspops">
		<div class="popup_box center">
			<a class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="action_wrap">
				<div>
					<div class="tit_c">신고내용</div>
					<table class="table_b" style="margin-bottom: 0px">
						<colgroup>
							<col width="14.3%" />
							<col width="19%" />
							<col width="14.3%" />
							<col width="19%" />
							<col width="14.3%" />
							<col width="19%" />
						</colgroup>
						<tbody>
							<tr>
								<th>등록일자</th>
								<td>2022-11-10</td>
								<th>진행상태</th>
								<td>신고</td>
								<th>신고유형</th>
								<td>안전</td>
							</tr>
							<tr>
								<th>신고자</th>
								<td colspan="5" class="report_table">
									(주)도경이에스 공용<!--신고자 소속-->
									/ 이효환<!--신고자-->
								</td>
							</tr>
							<tr>
								<th>장소</th>
								<td colspan="5" class="report_table">
									부산공장<!--대분류-->
									/ S1CCL<!--중분류-->
									/ S1CCL 케빈 앞<!--세부장소-->
								</td>
							</tr>
							<tr class="report_cont">
								<th>신고사항</th>
								<td colspan="5" class="report_table">
									<div style="height: 208px; overflow: auto">
										케빈 앞 바닥이 시멘트부분이 깨져서 패인 부분에 발이 걸려서
										넘어질 위험이 있습니다.<!--신고내용-->
									</div>
								</td>
							</tr>
							<tr>
								<th>신고사진</th>
								<td colspan="5" class="report_table table_imgs">
									<PImage
										:src="require('@/static/img/custom/test1.jpg')"
										alt="사진"
										preview
									/>
									<PImage
										:src="require('@/static/img/custom/test2.jpg')"
										alt="사진"
										preview
									/>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				<div>
					<div class="tit_c">조치내용</div>
					<table class="table_b" style="margin-bottom: 0px">
						<colgroup>
							<col width="14.3%" />
							<col width="35.7%" />
							<col width="14.3%" />
							<col width="35.7%" />
						</colgroup>
						<tbody>
							<tr>
								<th>조치일자</th>
								<td colspan="3" style="text-align:left">2022-12-01</td>
							</tr>
							<tr>
								<th>조치부서</th>
								<td class="report_table">
									냉연도금생산팀<!--배정된 현업팀-->
									/ 1EGL<!--배정된 현업팀 1EGL-->
								</td>
								<th>조치자</th>
								<td class="report_table">
									김동국
									<a
										class="report_view"
										@click="ui.isOrgPopupOpen = true"
										style="margin-left: 0.15rem"
										>조치자 변경</a
									>
								</td>
							</tr>
							<tr>
								<th>조치사항</th>
								<td colspan="3" class="report_table">
									<div style="height:182px;">
										<PTextarea
											placeholder="조치내용 작성 시, 신고내용을 바탕으로 어떠한 조치가 이루어 졌는지 구체적으로 작성하여 주세요."
										/>
										<div style="color:#888">ex) A4동 소화관 배관앞에 충돌방지용 표지판을 세워두고, 반사테이프부착<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;차후에는 파이프 보호용 가드레일을 설치해줄 것을 건의했습니다.</div>
									</div>
								</td>
							</tr>
							<tr class="report_table">
								<th>조치사진</th>
								<td colspan="3" class="report_table">
									<!--                <FileUpload-->
									<!--                    :multiple="true"-->
									<!--                    v-model:disabled="disableYn"-->
									<!--                    v-model:tmpFiles="prpsCntnFileList"-->
									<!--                    @select="getFiles"-->
									<!--                    @remove="getRemoveFiles"-->
									<!--                    :maxFileSize="100000000"-->
									<!--                    :fileLimit="2"-->
									<!--                    accept="image/*"></FileUpload>-->
									<PFileUpload
										name="demo[]"
										url="https://www.primefaces.org/upload.php"
										:multiple="true"
										accept="image/*"
										:max-file-size="1000000"
										:choose-label="'파일선택'"
										:show-upload-button="false"
										:show-cancel-button="false"
										@upload="onAdvancedUpload($event)"
										@select="onSelectedFiles"
									>
										<template #content="{ files, uploadedFiles }">
											<span v-for="file in files" :key="file">
												<PImage
													:src="file.objectURL"
													:alt="file.name"
													preview
												/>
												<PButton
													class="p-button-text p-button-secondary p-button-rounded"
													icon="pi pi-times"
													style="display: block"
												/>
											</span>
										</template>
										<!--
                  <template #empty>
                    <p>
                      조치사진을 첨부해주세요.
                    </p>
                  </template>
                  -->
									</PFileUpload>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			<PButton
				label="등록"
				class="p-button-sm search_btn stat_btn"
				@click.prevent="close"
			/>
		</div>
	</div>

	<!-- 상세 팝업 -->
	<PrpsstatTreePopup
		v-if="ui.isOrgPopupOpen"
		@close="ui.isOrgPopupOpen = false"
	/>
</template>
