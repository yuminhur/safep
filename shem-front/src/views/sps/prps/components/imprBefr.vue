<template>
	<div v-show="visibleYn">
		<div class="left_wrap">
			<!--<h1>개선 전 imprBefr</h1>-->
			<div>
				<div class="dot_text">개선 전</div>
				<Quill :disable-yn="disableYn" :cntn="prpsInfo.imprBefrCntn" />
				<!-- <Textarea   :disabled="disableYn" v-model="imprBefrCntn"></Textarea> -->
			</div>
			<div>
				<div class="dot_text">개선 전 사진</div>
				<FileUpload
					:multiple="true"
					:disabled="disableYn"
					:tmp-files="imprBefrFileList"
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

<script>
import baseMixins from '@/views/mixins/baseMixins.vue';
import FileUpload from '@/components/upload/FileUpload.vue';
import Quill from '@/components/editor/quill.vue';

export default {
	components: {
		FileUpload,
		Quill,
	},
	mixins: [baseMixins],
	props: {
		prpsInfo: Object,
		imprBefrFileList: Object,
		delFileList: Object,
		disableYn: Boolean,
		visibleYn: Boolean,
	},
	emits: [
		'imprBefrCntn',
		'imprBefrFileList',
		'update:imprBefrCntn',
		'update:imprBefrFileList',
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
			$this.$emit('update:imprBefrFileList', files);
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
