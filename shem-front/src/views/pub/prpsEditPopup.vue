<script>
import PButton from 'primevue/button';
import Textarea from 'primevue/textarea';
import FileUpload from 'primevue/fileupload';
import PImage from 'primevue/image';

export default {
	components: {
		PButton,
		Textarea,
		FileUpload,
		PImage,
	},
	data() {
		return {
			uploadedFiles: [],
			files: [],
			totalSize: 0,
			totalSizePercent: 0,
		};
	},
	methods: {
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
			<a class="popup_close">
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
								<th>장소</th>
								<td colspan="5" class="report_table">
									부산공장<!--대분류-->
									/ S1CCL<!--중분류-->
									/ S1CCL 케빈 앞<!--세부장소-->
								</td>
							</tr>
							<tr class="report_cont">
								<th>내용</th>
								<td colspan="5" class="report_table">
									<div style="height: 160px; overflow: auto">
										케빈 앞 바닥이 시멘트부분이 깨져서 패인 부분에 발이 걸려서
										넘어질 위험이 있습니다.<!--신고내용-->
									</div>
								</td>
							</tr>
							<tr>
								<th>신고사진</th>
								<td
									colspan="5"
									class="report_table"
									style="padding: 10px; max-height: 180px; overflow-y: auto"
								>
									<PImage
										:src="require('@/static/img/custom/test1.jpg')"
										alt="사진"
										width="195"
										preview
									/>
									<PImage
										:src="require('@/static/img/custom/test1.jpg')"
										alt="사진"
										width="195"
										preview
									/>
								</td>
							</tr>

							<!--
  <tr>
      <th>신고사진</th>
      <td>
          <Image :src="require('@/static/img/custom/test1.jpg')" alt="Image Text">
              <template #indicator>
                  Preview Content
              </template>
          </Image>
      </td>
  </tr>
  -->
							<tr>
								<th>신고자</th>
								<td colspan="5" class="report_table">
									(주)도경이에스 공용<!--신고자 소속-->
									/ 이효환<!--신고자-->
								</td>
							</tr>
							<tr>
								<th>처리부서</th>
								<td colspan="5" class="report_table">
									냉연도금생산팀<!--배정된 현업팀-->
									/ 1EGL<!--배정된 현업팀 1EGL-->
								</td>
							</tr>
							<tr>
								<th>처리자</th>
								<td colspan="5" class="report_table">
									김동국<!--처리자-->&nbsp;&nbsp;<a class="report_view"
										>처리자 변경</a
									>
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
							<col width="85.7%" />
						</colgroup>
						<tbody>
							<tr>
								<th>내용</th>
								<td colspan="5" class="report_table">
									<div>
										<Textarea
											placeholder="신고 내용을 자세히 기재해 주세요."
										></Textarea>
									</div>
								</td>
							</tr>
							<tr class="report_table">
								<th>조치사진</th>
								<td colspan="5">
									<!--                <FileUpload-->
									<!--                    :multiple="true"-->
									<!--                    v-model:disabled="disableYn"-->
									<!--                    v-model:tmpFiles="prpsCntnFileList"-->
									<!--                    @select="getFiles"-->
									<!--                    @remove="getRemoveFiles"-->
									<!--                    :maxFileSize="100000000"-->
									<!--                    :fileLimit="2"-->
									<!--                    accept="image/*"></FileUpload>-->
									<FileUpload
										name="demo[]"
										url="https://www.primefaces.org/upload.php"
										:multiple="true"
										accept="image/*"
										:max-file-size="1000000"
										:choose-label="'파일 선택'"
										:show-upload-button="false"
										:show-cancel-button="false"
										@upload="onAdvancedUpload($event)"
										@select="onSelectedFiles"
									>
										<template #content="{ files, uploadedFiles }">
											<div v-for="file in files" :key="file">
												<PImage
													:src="file.objectURL"
													:alt="file.name"
													width="100"
													preview
												/>
												<PButton
													class="p-button-text p-button-danger p-button-rounded"
													icon="pi pi-times"
												></PButton>
											</div>
										</template>
										<template #empty>
											<p>
												업로드할 사진을 선택하거나 이곳으로 드래그 앤
												드롭하세요.
											</p>
										</template>
									</FileUpload>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			<PButton label="등록" class="p-button-sm search_btn stat_btn"></PButton>
		</div>
	</div>
</template>
