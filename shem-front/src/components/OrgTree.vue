<script>
import Tree from 'primevue/tree';
import Trees from '@/utils/TreeNode.js';

export default {
	components: {
		Tree,
	},
	props: {
		modelValue: Array,
	},
	// inject: ['dialogRef'],
	data() {
		return {
			orgList: null,
			orgTreeData: [],
			selectedKeys: {},
			expandedKeys: { DKS: true },
		};
	},
	watch: {
		selectedKeys(v) {
			const arr = [];
			for (const id in v) {
				arr.push({
					orgId: id,
					orgNm: this.orgList.find((o) => o.orgId === id)?.orgNm,
				});
			}
			this.$emit('update:modelValue', arr);
			return arr;
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.getOrgTree();
		},
		getOrgTree() {
			const params = {};
			this.doGet('/ses/cmon/searchOrgTree.sm', params).then(
				(response) => {
					this.orgList = response.data.rtnData;
					this.setOrgs(this.orgList);
				},
				(error) => {
					console.log(error);
				},
			);
		},
		setOrgs(rawDataList) {
			let tree = new Trees('DKS', '동국제강');
			rawDataList.forEach((data) => {
				tree.insert(data.upOrgId, data.orgId, data.orgNm);
			});
			const arr = [tree.get()];
			arr[0].selectable = false;
			this.orgTreeData = arr;
		},
	},
};
</script>

<template>
	<Tree
		v-model:selectionKeys="selectedKeys"
		:value="orgTreeData"
		selection-mode="single"
		:filter="true"
		filter-mode="lenient"
		filter-placeholder="검색어를 입력해주세요"
		:expanded-keys="expandedKeys"
	/>
</template>
