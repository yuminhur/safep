<template>
    <div class="popup_wrap prpspops">
        <div class="popup_box center">
            <a class="popup_close">
                <i class="pi pi-times" style="font-size:24px;"></i>
            </a>
            <div class="tit_c">신고내용</div>
            <table class="table_b" style="margin-bottom:0px;">
                <colgroup>
                    <col width="105px">
                    <col width="110px">
                    <col width="105px">
                    <col width="110px">
                    <col width="105px">
                    <col width="110px">
                </colgroup>
                <tbody>
                    <tr>
                        <th>등록일자</th>
                        <td>2022-11-10</td>
                        <th>진행상태</th>
                        <td>신고</td>
                        <th>신고유형</th>
                        <td>안전</td>
                    </tr>
                    <tr>
                        <th>장소</th>
                        <td colspan="5" class="report_table">부산공장<!--대분류--> / S1CCL<!--중분류--> / S1CCL 케빈 앞<!--세부장소--></td>
                    </tr>
                    <tr class="report_cont">
                        <th>내용</th>
                        <td colspan="5" class="report_table">
                            <div style="height:160px;overflow:auto;">
                                케빈 앞 바닥이 시멘트부분이 깨져서 패인 부분에 발이 걸려서 넘어질 위험이 있습니다.<!--신고내용-->
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <th>신고사진</th>
                        <td colspan="5" class="report_table table_imgs" style="padding:10px;max-height:180px;overflow-y:auto;">
                            <PImage
								:src="require('@/static/img/custom/test1.jpg')"
								alt="사진"
								preview
							/>
                        </td>
                    </tr>
                    <tr>
                        <th>신고자</th>
                        <td colspan="5" class="report_table">(주)도경이에스 공용<!--신고자 소속--> / 이효환<!--신고자--></td>
                    </tr>
                    <tr>
                        <th>처리부서</th>
                        <td colspan="5" class="report_table">냉연도금생산팀<!--배정된 현업팀--> / 1EGL<!--배정된 현업팀 1EGL--></td>
                    </tr>
                    <tr>
                        <th>처리자</th>
                        <td colspan="5" class="report_table">김동국<!--처리자-->&nbsp;&nbsp;<a class="report_view">담당자 변경</a></td>
                    </tr>
                </tbody>
            </table>
            <Button label="신고철회" class="p-button-sm search_btn stat_btn"></Button>
            <Button label="담당팀 배정" class="p-button-sm search_btn stat_btn"></Button>
            <Button label="처리자 배정" class="p-button-sm search_btn stat_btn"></Button>
        </div>
    </div>
</template>

<script>
    import Button from 'primevue/button'
    import PImage from 'primevue/image';

    export default {
        components: {
            Button, PImage
        },
    }
</script>