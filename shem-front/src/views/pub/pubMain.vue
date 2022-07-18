<template>
    <Button label="Primary" />
    <Button label="Secondary" class="p-button-secondary" />
    <Button label="Success" class="p-button-success" />
    <Button label="Info" class="p-button-info" />
    <Button label="Warning" class="p-button-warning" />
    <Button label="Warning" class="p-button-help" />
    <Button label="Danger" class="p-button-danger" />
</template>

<script>

import Button from 'primevue/button';

export default {
    components: {
        Button: Button
    },
    data() {
        return {
            val : 12
        }
    }
};
</script>