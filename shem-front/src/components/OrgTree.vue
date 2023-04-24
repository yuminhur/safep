<script>
//23.02.17. sujeong 지주사 전환
import { SessionUtil } from '@/utils/sessionUtil.js';


import Tree from 'primevue/tree';
import Trees from '@/utils/TreeNode.js';

export default {
	components: {
		Tree,
	},
	props: {
		modelValue: {
			type: Array,
			required: true,
		},
		upOrgId: {
			type: String,
			required: true,
		},
		upOrgNm: {
			type: String,
			required: true,
		},
 
	},
	data() {
		return {
			orgList: null,
			orgTreeData: [],
			selectedKeys: {},
			expandedKeys: { DKS: true },
		};
	},
	//sujeong 지주사 전환
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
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
			if (this.upOrgId) {
				this.expandedKeys[this.upOrgId] = true;
			}

			this.getOrgTree();
		},
		getOrgTree() {
 			const params = {
				// upOrgId: this.upOrgId,
				// place1Cd: '01300',

				//23.02.17. sujeong 지주사 전환
				comOrgId: this.userInfo.comOrgId

				};
			this.doGet('/ses/cmon/searchOrgTree.sm', params).then(
				(response) => {
					this.orgList = response.data.rtnData;

					console.log("orgList" + JSON.stringify(this.orgList))
					this.setOrgs(this.orgList);
				},
				(error) => {
					console.log(error);
				},
			);
		},
		setOrgs(rawDataList) {

			//console.log("rawDataList=" + JSON.stringify((rawDataList)));


			let tree = new Trees(this.upOrgId, this.upOrgNm);
			rawDataList.forEach((data) => {
				tree.insert(data.upOrgId, data.orgId, data.orgNm);
			});

			//console.log("tree=" + JSON.stringify((tree)));
			 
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
		:expanded-keys="expandedKeys"
		:filter="true"
		filter-mode="lenient"
		filter-placeholder="검색어를 입력해주세요"
		scroll-height="400px"
		style="width: 400px; height: 450px"
	/>
</template>
