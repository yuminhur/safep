import router from '@/router';
import axios from 'axios';
import { SessionUtil } from '@/utils/sessionUtil.js';

const instance = axios.create({
	// baseURL: "http://localhost:8080/api",
	// baseURL: "http://127.0.0.1:8310",
	method: 'post',
	responseType: 'json',
});

instance.interceptors.request.use(
	(config) => {
		// console.log(config);
		if (!config.headers['Content-Type']) {
			config.headers['Content-Type'] = 'application/json; charset=utf-8';
		}

		if (config.url !== '/login.eim' && !config.url.includes('/api/public/')) {
			if (!SessionUtil.getToken()) {
				router.replace({ name: 'login' });
			} else {
				config.headers['Authorization'] = 'Bearer ' + SessionUtil.getToken();
			}
		}

		return config;
	},
	(error) => {
		console.error(error);
		return Promise.reject(error);
	},
);

instance.interceptors.response.use(
	(response) => {
		// return response.data;
		return response;
	},
	async (error) => {
		const originalConfig = error.config;
		if (originalConfig.url !== '/login.eim' && error.response) {
			// Access Token was expired 재발급
			if (error.response.status === 401 && !originalConfig._retry) {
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
			} else if (error.response.status === 403) {
				this.alert('세션이 종료되었습니다.\n다시 로그인 해주세요.');
				await router.replace({ name: 'login' });
			} else {
				if (originalConfig.url !== '/logout.eim') {
					this.alert(
						'서버와 통신중 오류가 발생되었습니다.\n다시 시도해 주시기 바랍니다.',
					);
				}
			}
		}

		return Promise.reject(error);
	},
);

export default instance;
