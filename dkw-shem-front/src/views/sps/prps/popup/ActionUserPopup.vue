<script>
import Tree from 'primevue/tree';
import { SessionUtil } from '@/utils/sessionUtil.js';
export default {
	components: { Tree },
	props: {
		orgId: {
			type: String,
		},
		orgNm: {
			type: String,
			required: true,
		},

		comOrgId: {
			type: String,
			required: true,
		},

	},
	emits: ['select', 'close'],
	data() {
		return {
			selectedNodes: [],
			selectedNode: null,
			personList: null,
			treeData: [],
			expandedKeys: {},
		};
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			if (this.orgId) {
				this.expandedKeys['_' + this.orgId] = true;
			}

			this.getTreeData();
		},
		getTreeData() {
			const params = {
				//orgId: this.orgId,
				// place1Cd: '01300',
				comOrgId: SessionUtil.getUserInfo().comOrgId

			};

			let orgId = "";

			if (this.orgId == 'DKS50106510') {
				orgId = "DKW50106510";
			} else if (this.orgId == 'DKS50149869') {
				orgId = 'DKW50149869'
			} else {
				orgId = this.orgId
			}

			this.doGet('/ses/cmon/searchOrgPersonTree.sm', params).then(
				(response) => {

					let personList = response.data.rtnData;
					console.log("personList1="+JSON.stringify(personList))
					personList = personList.filter(
						(o) => o.orgId === orgId && o.socialPerId,
					);
					console.log("personList2=" + JSON.stringify(personList))
					this.personList = personList;
					this.setTree(personList);
				},
				(error) => {
					console.log(error);
				},
			);
		},
		setTree(personList) {
			const data = [
				{
					key: '_' + this.orgId,
					label: this.orgNm,
					icon: 'pi pi-folder',
					selectable: false,
					children: [],
				},
			];

			personList.forEach((o) => {
				data[0].children.push({
					key: o.socialPerId,
					label: o.displayName,
					icon: 'pi pi-user',
				});
			});
			this.treeData = data;
		},
		nodeSelect(node) {
			this.selectedNode = node;
		},
		select() {

			this.$emit('select', {
				userId: this.selectedNode.key,
				userNm: this.selectedNode.label,
			});
			this.close();
		},
		close() {
			this.$emit('close');
		},
	},
};
</script>

<template>
	<div class="tree_popup">
		<div class="popup_box center">
			<a class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">조치자 지정</div>
			<div class="group_tree">
				<Tree v-model:selectionKeys="selectedNodes" :value="treeData" selection-mode="single"
					:expanded-keys="expandedKeys" @node-select="nodeSelect" />
			</div>
			<PButton label="지정" class="p-button-sm search_btn stat_btn" @click.prevent="select" />
		</div>
	</div>
</template>
