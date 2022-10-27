import { createApp } from 'vue';
import App from '@/app.vue';
import router from '@/router';
import store from '@/store';
import PrimeVue from 'primevue/config';
import axios from 'axios';
import _ from 'lodash';
// import VueCookies from 'vue3-cookies';
import $ from 'jquery';
// import mitt from 'mitt';
import globalMethods from '@/utils/globalMethods.js';
import { WebUtil } from '@/utils/webUtil.js';
import locale from '@/utils/locales.js';

import baseMixin from '@/mixins/baseMixin';

import DialogService from 'primevue/dialogservice';

// Util
import numeral from 'numeral';

/**
 * vue3-cookies
 * npm install vue-cookies
 * https://www.npmjs.com/package/vue3-cookies
 */

/**
 * vue3-datepicker
 * npm install vue3-datepicker --save
 * https://www.npmjs.com/package/vue3-datepicker
 * import Datepicker from '../src/datepicker/Datepicker.vue'
    components: {
        Datepicker
    },
 */

/**
 * npm install chart.js @j-t-mcc/vue3-chartjs
 * https://vuejsexamples.com/a-simple-chartjs-wrapper-for-vue3/
 * https://www.chartjs.org/docs/latest/getting-started/usage.html
 *
 * 도넛라벨
 * npm i chartjs-plugin-doughnutlabel-v3
 * https://www.npmjs.com/package/chartjs-plugin-doughnutlabel-v3
 */

/**
 * 이벤트 버스
 * npm install --save mitt
 * https://zincod.tistory.com/237
 */

/**
 * npm install primevue@^3 --save
 * npm install primeicons --save
 * https://www.primefaces.org/primevue/setup
 */

/**
 * Axios
 * npm install --save axios
 */

/**
 * vue3-html2pdf
 * npm i vue3-html2pdf
 * https://github.com/raiblaze/vue3-html2pdf
 */

import DefaultLayout from '@/layouts/default-layout';
import PublicLayout from '@/layouts/public-layout';
import AdminLayout from '@/layouts/admin-layout';
import PubLayout from '@/layouts/pub-layout';

window.$ = $;

// const emitter = mitt();

const app = createApp(App);
app.config.globalProperties.$axios = axios;
app.config.globalProperties.$store = store;
app.config.globalProperties._ = _;
// app.config.globalProperties.emitter = emitter;
app.config.globalProperties.WebUtil = WebUtil;
app.config.globalProperties.$numeral = numeral;

app.mixin(baseMixin);

console.log('#### process.env', process.env);

/**
 * Component Registration
 */
// layouts
app.component('DefaultLayout', DefaultLayout);
app.component('PublicLayout', PublicLayout);
app.component('AdminLayout', AdminLayout);
app.component('PubLayout', PubLayout);

app.use(router);
app.use(store);
app.use(PrimeVue, locale);
app.use(DialogService);
// app.use(emitter);
// app.use(VueCookies, {
//     // expireTimes: 60 * 60 * 24 * 30, // 1달
//     // maxAge: 60*60*24*30,
//     expireTimes: "30d",
//     path: "/",
//     secure: true,
//     sameSite: "None"
// });
app.use(globalMethods);

app.mount('#app');
