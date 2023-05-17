<script>
import Tree from 'primevue/tree';
import Trees from '@/utils/TreeNode.js';

import { SessionUtil } from '@/utils/sessionUtil';

export default {
	components: {
		Tree,
	},
	props: {
		modelValue: {
			type: Array,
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
	computed: {
	//지주사전환.sujeong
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
			this.getOrgTree();
		},
		getOrgTree() {

			
			const params = {
				//지주사분리.sujeong
				comOrgId: this.userInfo.comOrgId,
			}

			this.doPostJson('/common/getOrgTree.eim', params).then(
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
			let tree = null;
			const comOrgId = this.userInfo.comOrgId
			if (comOrgId == 'DKS') {
				tree = new Trees('DKS', '동국제강');
			} else if (comOrgId == 'DKW') {
				tree =new Trees('DKW', '동국씨엠');
			} else {
				tree = new Trees('DKH', '동국홀딩스');
			}
 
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
		filter-mode="strict"
		:expanded-keys="expandedKeys"
		scroll-height="570px"
		style="width: 600px; height: 600px"
	/>

	<!--	<CustomModal ref="baseModal" :is-open="isOpen" @close="closePopup">-->
	<!--		<div class="tit_c">대상 등록</div>-->
	<!--		<div class="tree_wrap">-->
	<!--			<Tree-->
	<!--				selectionMode="checkbox"-->
	<!--				:value="orgTreeData"-->
	<!--				v-model:selectionKeys="selectedKeys"-->
	<!--				@nodeSelect="onNodeSelect"-->
	<!--				@nodeUnselect="onNodeUnselect"-->
	<!--			>-->
	<!--			</Tree>-->
	<!--		</div>-->
	<!--		<a class="btn_next_sm" @click="selectOrg">선택</a>-->
	<!--	</CustomModal>-->
</template>
