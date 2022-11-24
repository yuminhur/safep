<template>
    <div class="cont">
        <div class="w1200">
            <div class="tit_a center">신고하기</div>
            <br>
            <div class="border_box" style="padding:35px 45px 45px;">
                <div class="report_caution">
                    <span class="dot_text">안전신문고는 전 근로자를 대상으로 하는 동국제강의 안전보건에 관한 제보 공간으로, 제보사항은 안전보건의 목적으로만 활용됩니다.</span><br>
                    <span class="dot_text">근로자의 소중한 안전신고를 통해 동국제강의 안전보건 수준 향상에 활용하고자 하오니 적극적인 협조바랍니다.</span><br>
                    <span class="dot_text">자료가 부정하거나 사실에 근거하지 않은 내용은 처리되지 않으니 구체적으로 작성하여 주시기 바랍니다.</span><br>
                    <span class="dot_text" style="color:#C51F2A">현업 담당자 배정 후에는 신고 철회가 불가하므로 다시 확인하시고 신청해 주시기 바랍니다.</span>
                </div>
                <table class="reportw_table">
                    <colgroup>
                        <col width="10%">
                        <col width="40%">
                        <col width="10%">
                        <col width="40%">
                    </colgroup>
                    <tbody>
                        <tr>
                            <th>제안자 <b>*</b></th>
                            <td><InputText  :disabled="disableYn" type="text" /></td>
                            <th>소속 <b>*</b></th>
                            <td><InputText  :disabled="disableYn" type="text" /></td>
                        </tr>
                        <tr>
                            <th>연락처 <b>*</b></th>
                            <td class="phone_num">
                                <Dropdown   :disabled="disableYn" placeholder="010" />
                                <span style="line-height:35px;">-</span>
                                <InputText  :disabled="disableYn" type="text" />
                                <span style="line-height:35px;">-</span>
                                <InputText  :disabled="disableYn" type="text" />
                            </td>
                            <th>신고유형 <b>*</b></th>
                            <td>
                                <ul class="report_type">
                                    <li>
                                        <RadioButton name="list" value="none"></RadioButton>
                                        <label for="">&nbsp;안전</label>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none"  ></RadioButton>
                                        <label for="">&nbsp;보건</label>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none"  ></RadioButton>
                                        <label for="">&nbsp;소방</label>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none"  ></RadioButton>
                                        <label for="">&nbsp;환경</label>
                                    </li>
                                </ul>
                            </td>
                        </tr>
                        <tr>
                            <th>장소 <b>*</b></th>
                            <td><Dropdown   :disabled="disableYn" placeholder="장소 선택" /></td>
                            <th>라인 <b>*</b></th>
                            <td><Dropdown   :disabled="disableYn" placeholder="라인 선택" /></td>
                        </tr>
                        <tr>
                            <th>상세장소 <b>*</b></th>
                            <td colspan="3"><InputText  :disabled="disableYn" type="text" placeholder="상세 위치를 기입해주세요."/></td>
                        </tr>
                        <tr>
                            <th>제목 <b>*</b></th>
                            <td colspan="3"><InputText  :disabled="disableYn" type="text" placeholder="제목을 기입해주세요."/></td>
                        </tr>
                        <tr>
                            <th>신고내용 <b>*</b></th>
                            <td colspan="3"><Textarea  :disabled="disableYn" type="text" placeholder="신고내용을 상세히 작성해주세요."/></td>
                        </tr>
                        <tr>
                            <th>신고사진 <b>*</b></th>
                            <td colspan="3">
                                <FileUpload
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
													style="display:block"
												></PButton>
											</span>
										</template>
								</FileUpload>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
           <div class="agreement">
                <span>
                    신고 접수에 따른 처리 및 진행상황 안내를 위해 개인정보 수집·이용에 동의 하시겠습니까?<br>
                    필수 동의를 거부하실 경우 신문고 서비스 이용이 제한됩니다.
                </span>
                <ul>
                    <li>
                        <RadioButton name="list" value="none"  ></RadioButton>
                        <label for="">&nbsp;동의(필수)</label>
                    </li>
                    <li>
                        <RadioButton name="list" value="none"  ></RadioButton>
                        <label for="">&nbsp;동의 안함</label>
                    </li>
                </ul>
            </div>
            <div class="report_btns">
                <Button class="btn_next_lg center" label="등록"/>
            </div>
        </div>
    </div>
</template>

<script>
    import Button from 'primevue/button'
    import PImage from 'primevue/image'
    import RadioButton     from 'primevue/radiobutton'
    import InputText       from 'primevue/inputtext' 
    import Dropdown        from 'primevue/dropdown' 
    import Checkbox from 'primevue/checkbox'
    import Textarea from 'primevue/textarea'
    import FileUpload from 'primevue/fileupload'
    import PButton from 'primevue/button'   

    export default {
        components: {
            Button,
            PButton,
            PImage,
            RadioButton,
            InputText, 
            Dropdown,
            Checkbox,
            Textarea,
            FileUpload,
        },
        data() {
		return {
			uploadedFiles: [],
			files: [],
			totalSize: 0,
			totalSizePercent: 0,
            agreement: [],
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
    }
</script>
