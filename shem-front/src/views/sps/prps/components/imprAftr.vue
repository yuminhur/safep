<script>
import baseMixins from '@/views/mixins/baseMixins.vue';
import Textarea from 'primevue/textarea';
import FileUpload from '@/components/upload/FileUpload.vue';
import Quill from '@/components/editor/quill.vue';

export default {
	components: {
		Textarea,
		FileUpload,
		Quill,
	},
	mixins: [baseMixins],
	props: {
		prpsInfo: Object,
		imprAftrFileList: Object,
		delFileList: Object,
		disableYn: Boolean,
		visibleYn: Boolean,
	},
	emits: [
		'update:prpsInfo',
		'update:imprAftrFileList',
		'imprAftrFileList',
		'imprAftrCntn',
	],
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
			$this.$emit('update:imprAftrFileList', files);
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

<template>
	<div v-show="visibleYn">
		<div class="left_wrap">
			<div>
				<div class="dot_text">개선 후</div>

				<Quill :cntn="prpsInfo.imprAftrCntn" :disable-yn="false"></Quill>
				<!-- <Textarea   :disabled="disableYn" v-model="prpsInfo.imprAftrCntn"></Textarea> -->
			</div>
			<div>
				<div class="dot_text">개선 후 사진</div>
				<FileUpload
					:multiple="true"
					:disabled="disableYn"
					:tmp-files="imprAftrFileList"
					:max-file-size="100000000"
					:file-limit="10"
					accept="image/*"
					@select="getFiles"
					@remove="getRemoveFiles"
				>
				</FileUpload>
			</div>
		</div>
		<div class="line" style="margin: 20px 0px"></div>
	</div>
</template>
