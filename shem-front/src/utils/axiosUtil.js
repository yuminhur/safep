import axios from "axios"

const instance = axios.create({
    // baseURL: "http://localhost:8080/api",
    baseURL: "http://localhost:8310",
    method : 'post',
    responseType: 'json'
});

instance.interceptors.request.use(
    function (config) {
        console.log(config);
        const token = "";
        config.headers["Content-Type" ] = "application/json; charset=utf-8";
        config.headers["Authorization"] = 'Bearer ' + token;
        return config;
    },
    function (error) {
        console.log(error);
        return Promise.reject(error);
    }
);

instance.intercepters.response.use(
    function (response) {
        // return response;
        return response.data.data;
    },
    async function (error) {
        console.log(error)
        const originalConfig = error.config;
        if ( originalConfig.url !== "/auth/signin" && error.response )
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
        }

        return Promise.reject(err);
    }
)

export default instance;