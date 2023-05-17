<script>
import Tree from 'primevue/tree';
import Trees from '@/utils/TreeNode.js';

export default {
	components: {
		Tree,
	},
	data() {
		return {
			orgList: [],
			selectedKeys: null,
		};
	},
	mounted() {
		let $this = this;
		$this.init();
	},
	methods: {
		init() {
			const $this = this;
			this.isOpen = true;
			$this.initData();
			$this.searchOrgTree();
		},
		initData() {},
		closePopup() {
			this.isOpen = false;
		},
		searchOrgTree() {
			const $this = this;
			const params = {};
			$this.doPost('/ses/cmon/searchOrgTree.ss', params).then(
				function (response) {
					$this.setOrgList(response.data.rtnData);
				},
				function (error) {
					console.log(error);
				},
			);
		},
		setOrgList(rawDataList) {
			let $this = this;
			// console.log(rawDataList);

			let tree = new Trees('DKS', '동국제강');

			_.forEach(rawDataList, function (data) {
				tree.insert(data.upOrgId, data.orgId, data.orgNm);
			});
			$this.orgList = [tree.get()];
		},
		onNodeSelect(node) {
			console.log('onNodeSelect');
			this.selectOrg(node);
		},
		onNodeUnselect(node) {
			console.log('onNodeUnselect');
			console.log(node);
		},
		selectOrg(node) {
			//console.log(node.key);
			this.$emit('selectOrg', node);
		},
	},
};
</script>

<template>
	<div class="tree_wrap left">
		<div class="tree_h" style="width: 350px; height: 600px">
			<Tree
				v-model:selectionKeys="selectedKeys"
				selection-mode="single"
				:value="orgList"
				@nodeSelect="onNodeSelect"
				@nodeUnselect="onNodeUnselect"
			/>
			<a class="btn_next_sm" style="position: fixed; bottom: 100px; left: 6%"
				>선택</a
			>
		</div>
	</div>
</template>
