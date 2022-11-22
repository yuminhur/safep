<script>
import baseMixins from '@/views/mixins/baseMixins.vue';
import FileUpload from '@/components/upload/FileUpload.vue';

export default {
	components: {
		FileUpload,
	},
	mixins: [baseMixins],
	props: {
		disableYn: Boolean,
		visibleYn: Boolean,

		atchFileList: Object,
		delFileList: Object,
	},
	emits: ['atchFileList', 'update:atchFileList'],
	data: function () {
		return {
			params: {
				prpsNo: '',
			},
		};
	},
	watch: {},
	mounted: function () {},
	methods: {
		init: function () {},
		getFiles(files) {
			let $this = this;
			$this.$emit('update:atchFileList', files);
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

<template>
	<div v-show="true" class="report_form atchfile">
		<div class="dot_text tit_bottom">첨부파일</div>
		<FileUpload
			:tmp-files="atchFileList"
			:max-file-size="100000000"
			:file-limit="10"
			@select="getFiles"
			@remove="getRemoveFiles"
		>
		</FileUpload>
	</div>
</template>
