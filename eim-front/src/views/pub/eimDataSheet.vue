<template>
     <div v-cloak>

     <div class="conts02">
        <div class="main_title">
            <h3>동국홀딩스 ESG Data</h3>
            <p>ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG 경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로 입증해야 합니다.<br />체계적이고 투명한 동국홀딩스 ESG Data 관리를 위해 ESG Data Sheet 시스템을 시작합니다.
            </p>
        </div>
 
        <div class="pn_border_box">

            <!-- 일반 -->
            <Panel header="일반" :toggleable="true" :collapsed="true">
                <template #icons>
                <button class="hide_btn">
                    보기
                </button>
                </template>
                
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn_minus">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center files_btn">
                                    <a href="#" title="파일다운로드">
                                        <i class="pi pi-file"></i>
                                    </a>
                                </td>
                                <td class="align_center link_btn">
                                    <a href="#" title="링크바로가기">
                                        <img src="../../static/img/custom/link_btn.png" alt="linkicon">
                                    </a>
                                </td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 환경 -->
            <Panel header="환경" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 인권보호 -->
            <Panel header="인권보호" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 노동/인적자원개발 -->
            <Panel header="노동/인적자원개발" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 다양성 및 포용성 -->
            <Panel header="다양성 및 포용성" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 안전 및 보건 -->
            <Panel header="안전 및 보건" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 준법경영 -->
            <Panel header="준법경영" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 정보보호 -->
            <Panel header="정보보호" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 사회공헌 및 지역사회 소통 -->
            <Panel header="사회공헌 및 지역사회 소통" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 윤리경영 -->
            <Panel header="윤리경영" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 공급망 -->
            <Panel header="공급망" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel> 

            <!-- 경영권 안정성 -->
            <Panel header="경영권 안정성" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 주주권리보호 -->
            <Panel header="주주권리보호" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 이사회 -->
            <Panel header="이사회" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 감사 -->
            <Panel header="감사" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>

            <!-- 조세회계 -->
            <Panel header="조세회계" :toggleable="true" :collapsed="true">
                <div class="table_scroll">
                    <table>
                        <colgroup>
                            <col width="160px">
                            <col width="240px">
                            <col width>
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="103px">
                            <col width="110px">
                            <col width="110px">
                        </colgroup>

                        <thead>
                            <tr>
                                <th class="align_left">Key Issue</th>
                                <th class="align_left">Index</th>
                                <th class="align_left index_btn">Index 정의 및 참고사항</th>
                                <th class="align_center">단위</th>
                                <th class="align_right">2019</th>
                                <th class="align_right">2020</th>
                                <th class="align_right">2021</th>
                                <th class="align_center">Files</th>
                                <th class="align_center">Link</th>
                            </tr>
                        </thead>

                        <tbody>
                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">기업지배구조헌장 공개</td>
                                <td class="align_left">투명하고 건전한 지배구조 확립과 주주권익 보호, 공정한 기업활동에 대한 기업의 의지를 담은 기본적인 준칙</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 정보공개</td>
                                <td class="align_left">지속가능경영보고서 공개</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">ESG 총괄조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>

                            <tr>
                                <td class="align_left">ESG 전담조직</td>
                                <td class="align_left">윤리경영 전담조직</td>
                                <td class="align_left">-</td>
                                <td class="align_center">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_right">-</td>
                                <td class="align_center"></td>
                                <td class="align_center"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </Panel>
        </div>

     </div>
        
    </div>
</template>

<style scoped>
li {
    font-size: 20px;
    margin-bottom: 15px;
}
</style>

<script>
    import InputText from 'primevue/inputtext' 
    import Dropdown from 'primevue/dropdown'
    import Checkbox from 'primevue/checkbox'
    import DataTable from 'primevue/datatable'
    import Row from 'primevue/row'
    import ColumnGroup from 'primevue/columngroup'
    import Column from 'primevue/column'
    import Button from 'primevue/button'
    import Panel from 'primevue/panel'

    export default {
        components: {
            InputText, Dropdown, DataTable, Column, Button, ColumnGroup, Row, Checkbox, Panel
        },
        data() {
            return {
                list: 'none'
            }
        },

        
    };
</script>