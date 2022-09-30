import axios from "axios"
import { SessionUtil } from '@/utils/sessionUtil.js'
import router from '@/router'

const instance = axios.create({
    // baseURL: "http://localhost:8080/api",
    // baseURL: "http://127.0.0.1:8310",
    method : 'post',
    responseType: 'json'
});

instance.interceptors.request.use(
    function (config) {
        // console.log(config);
        if ( !!!config.headers["Content-Type"] ) {
            config.headers["Content-Type"] = "application/json; charset=utf-8";
        }

        if ( config.url !== "/shem/login.sm" )
        {
            if ( !SessionUtil.getToken() ) {
                router.replace({name: 'login'});
            } else {
                config.headers["Authorization"] = 'Bearer ' + SessionUtil.getToken();
            }            
        }
        
        return config;
    },
    function (error) {
        console.log(error);
        return Promise.reject(error);
    }
);

instance.interceptors.response.use(
    function (response) {
        // return response.data;
        return response;
    },
    async function (error) {
        const originalConfig = error.config;
        if ( originalConfig.url !== "/shem/login.sm" && error.response )
        {
            // Access Token was expired 재발급
            if ( error.response.status === 401 && !originalConfig._retry )
            {
                originalConfig._retry = true;
                try {
                    // const rs = await axiosInstance.post("/auth/refreshtoken", {
                    //     refreshToken: TokenService.getLocalRefreshToken(),
                    // });
                    // const { accessToken } = rs.data;
                    // store.dispatch('auth/refreshToken', accessToken);
                    // TokenService.updateLocalAccessToken(accessToken);

                    // return axiosInstance(originalConfig);
                } catch (_error) {
                    return Promise.reject(_error);
                }
            }
            else if ( error.response.status === 403 )
            {
                alert('세션이 종료되었습니다.\n다시 로그인 해주세요.');
                router.replace({name: 'login'});
            }
            else
            {
                if ( originalConfig.url !== "/shem/logout.sm" ) {
                    alert('서버와 통신중 오류가 발생되었습니다.\n다시 시도해 주시기 바랍니다.');
                }
            }
        }

        return Promise.reject(error);
    }
)

export default instance;