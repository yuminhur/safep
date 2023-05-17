const api = {
    harbor: {
        all(callback) {
            const harbors = [
                {
                    seq: 398,
                    place: '제주항 국제 여객 터미널',
                    latVal:33.52456237850086,
                    lonVal:126.54371888191963, 
                    addr: '제주시 제주항',
                    valdRngeDist: 50,
                },
                {
                    seq: 399,
                    place: '통영항',
                    latVal:34.83952733985843,
                    lonVal:128.42015935198992, 
                    addr: '통영시 통영항',
                    valdRngeDist: 50
                },
                {
                    seq: 400,
                    place: '국제 부산 크루즈 터미널',
                    latVal:35.07980714092641,
                    lonVal:129.0798233676466,
                    addr: '부산시 부산항', 
                    valdRngeDist: 50
                }
            ];
            callback({ success: true, harbors });
        }
    }
}

export default api;