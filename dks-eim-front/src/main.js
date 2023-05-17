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
import DefaultLayout from '@/layouts/DefaultLayout';
import PublicLayout from '@/layouts/PublicLayout';
import AdminLayout from '@/layouts/AdminLayout';
import PubLayout from '@/layouts/PubLayout';

import PInputText from 'primevue/inputtext';
import PTextarea from 'primevue/textarea';
import PCheckbox from 'primevue/checkbox';
import PRadioButton from 'primevue/radiobutton';
import PDropdown from 'primevue/dropdown';
import PButton from 'primevue/button';
import PToggleButton from 'primevue/togglebutton';
import PCalendar from 'primevue/calendar';
import PDataTable from 'primevue/datatable';
import PColumnGroup from 'primevue/columngroup';
import PRow from 'primevue/row';
import PColumn from 'primevue/column';
import PImage from 'primevue/image';
import PFileUpload from 'primevue/fileupload';
import PPanel from 'primevue/panel';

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

// console.log('#### process.env', process.env);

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

// PrimeVUE components
app.component('PInputText', PInputText);
app.component('PTextarea', PTextarea);
app.component('PCheckbox', PCheckbox);
app.component('PRadioButton', PRadioButton);
app.component('PDropdown', PDropdown);
app.component('PButton', PButton);
app.component('PToggleButton', PToggleButton);
app.component('PCalendar', PCalendar);
app.component('PDataTable', PDataTable);
app.component('PColumnGroup', PColumnGroup);
app.component('PRow', PRow);
app.component('PColumn', PColumn);
app.component('PImage', PImage);
app.component('PFileUpload', PFileUpload);
app.component('PPanel', PPanel);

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
