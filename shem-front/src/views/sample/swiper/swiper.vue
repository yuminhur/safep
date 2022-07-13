<template>
    <div class="row">
        <div class="col-lg-12 mb-4">
            <div class="card shadow mb-4">
                <div class="card-body">
                    <h6>여기는 위에꺼</h6>
                </div>
            </div>

            <div class="card shadow mb-4">
                <div class="card-body">
                    <Swiper
                        v-bind="swiperOptions"
                        class="movie-swiper">
                        <SwiperSlide v-for="item in items" :key="item.title">
                            <SwpItem :title="item.title" :content="item.content"></SwpItem>
                        </SwiperSlide>
                    </Swiper>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
// Import Swiper Vue.js components
// import { Navigation, Pagination, Scrollbar, A11y } from 'swiper';

// Import Swiper Vue.js components
import { Swiper, SwiperSlide } from 'swiper/vue';

import SwpItem from '@/views/sample/swiper/swipeItem.vue'

// Import Swiper styles
import 'swiper/css';
import 'swiper/css/navigation';
import 'swiper/css/pagination';
import 'swiper/css/scrollbar';

export default {
    components: {
        Swiper,
        SwiperSlide,
        SwpItem
    },
    setup() {
        const onSwiper = (swiper) => {
            console.log(swiper);
        };

        const onSlideChange = () => {
            console.log('slide change');
        };
      
        return {
            onSwiper,
            onSlideChange,
        };
    },
    data() {
        return {
            swiperOptions: {
                // 네비게이션
                navigation: false,
                // 페이지네이션
                pagination: true,
                slidesPerView: 6,
                slidesPerGroup: 6,
                spaceBetween: 10,
                // 반응형 breakpoints
                breakpoints: {
                    375: {
                        slidesPerView: 1,
                    },
                    425: {
                        slidesPerView: 2,
                        slidesPerGroup: 2,
                    },
                    768: {
                        slidesPerView: 3,
                        slidesPerGroup: 3,
                    },
                    1024: {
                        slidesPerView: 4,
                        slidesPerGroup: 4,
                    },
                    1400: {
                        slidesPerView: 5,
                        slidesPerGroup: 5,
                    },
                },
            },
            items: [
                {title: '건강', content:'건강은 중요하지'},
                {title: '심박수', content:'너무 빨라여'},
                {title: '스트레스', content:'스터레스 이빠이'},
            ]
        }
    }
};
</script>