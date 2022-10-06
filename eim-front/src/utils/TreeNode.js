class Trees
{
    constructor(key, value = key)
    {
        // this.root = new TreeNode(key, value);
        this.root = this.makeItem(key, value);
    }
  
    *preOrderTraversal(node = this.root) {
        yield node;
        if (!!node.children && node.children.length>0) {
            for (let child of node.children) {
                yield* this.preOrderTraversal(child);
            }
        }
    }
  
    *postOrderTraversal(node = this.root) {
        if (!!node.children && node.children.length>0) {
            for (let child of node.children) {
                yield* this.postOrderTraversal(child);
            }
        }
        yield node;
    }
  
    insert(parentNodeKey, key, value = key) {
        for (let node of this.preOrderTraversal()) {
            if (node.key === parentNodeKey) {
                if ( !node['children'] ) {
                    node['children'] = [];
                }
                node['children'].push(this.makeItem(key, value));
                return true;
            }
        }
        return false;
    }
  
    remove(key) {
        for (let node of this.preOrderTraversal()) {
            const filtered = node.children.filter(c => c.key !== key);
            if (filtered.length !== node.children.length) {
                node.children = filtered;
                return true;
            }
        }
        return false;
    }
  
    find(key) {
        for (let node of this.preOrderTraversal()) {
            if (node.key === key) return node;
        }
        return undefined;
    }

    makeItem(key, value = key) {
        return {
            'key'  : key,
            'label': value,
            'children': []
        }
    }

    get() {
        return this.root;
    }
}

export default Trees