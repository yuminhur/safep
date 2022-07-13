<template>
    <div class="mb-3">
        <div class="col-6">
            <span>{{title}}</span>
        </div>
        <div class="col-6">
            <span>{{content}}</span>
        </div>
    </div>
</template>

<script>
export default {
    props: [
        'title', 'content'
    ],
    methods: {

    },
    mounted: function() {
        console.log(this.title + ' init');
    }
}
</script>
