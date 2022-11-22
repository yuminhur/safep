<template>
	<div class="report_form">
		<div class="report_tit">
			<div class="dot_text">제목</div>
			<InputText
				:modelValue="prpsInfo.prpsTitl"
				:disable-yn="disableYn"
				placeholder="제목"
			/>
		</div>
		<div class="line"></div>
		<div class="left">
			<span class="dot_text tit_bottom">제안 내용</span>
			<div style="clear: both">
				<Textarea
					:modelValue="prpsInfo.prpsCntn"
					:disabled="disableYn"
					placeholder="신고 내용을 자세히 기재해 주세요."
					style="height: 337px"
				/>
				<!--
        <Quill :disableYn="disableYn"
           v-model:cntn="prpsInfo.prpsCntn"
        ></Quill>
        -->
			</div>
		</div>

		<div class="right">
			<div class="dot_text tit_bottom">사진</div>
			<FileUpload
				:multiple="true"
				:disabled="disableYn"
				:tmp-files="prpsCntnFileList"
				:max-file-size="100000000"
				:file-limit="10"
				accept="image/*"
				@select="getFiles"
				@remove="getRemoveFiles"
			></FileUpload>
		</div>
	</div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue';
import InputText from 'primevue/inputtext';
import Textarea from 'primevue/textarea';
import FileUpload from '@/components/upload/FileUpload.vue';
import Quill from '@/components/editor/quill.vue';

export default {
	components: {
		InputText,
		Textarea,
		FileUpload,
		Quill,
	},
	mixins: [baseMixins],
	props: {
		prpsInfo: Object,
		prpsCntnFileList: Object,
		delFileList: Object,
		disableYn: Boolean,
		visibleYn: Boolean,
	},
	emits: ['update:prpsCntnFileList', 'prpsCntnFileList'],
	data() {
		return {
			params: {
				prpsNo: '',
			},
		};
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {},
		getFiles(files) {
			let $this = this;

			$this.$emit('update:prpsCntnFileList', files);
		},
		getRemoveFiles(files) {
			let $this = this;
			if (files.fileNo) {
				$this.delFileList.push(files.fileNo.toString());
			}
		},
	},
};
</script>
<style scoped>
span {
	float: left;
}

.left {
	width: 49%;
}

.right {
	width: 49%;
}

Textarea {
	resize: none;
	height: 150px;
}
</style>
