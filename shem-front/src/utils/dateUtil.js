import moment from "moment";
import { WebUtil } from '@/utils/webUtil.js'

export const TODAY   = 'TODAY';
export const WEEK_1  = 'WEEK_1';
export const MONTH_1 = 'MONTH_1';
export const MONTH_3 = 'MONTH_3';
export const MONTH_6 = 'MONTH_6';
export const YEAR_1  = 'YEAR_1';
export const YEAR_3  = 'YEAR_3';
export const YEAR_5  = 'YEAR_5';

export const YEAR_FORMAT = 'YYYY';
export const DATE_FORMAT = 'YYYY-MM-DD';
export const TIME_FORMAT = 'HH:mm:ss';
export const DATETIME_FORMAT = DATE_FORMAT + '. ' + 'HH:mm';
export const SHORT_DATETIME_FORMAT = 'YY-MM-DD' + '. ' + 'HH:mm';

export const DATE_FORMAT_WITHOUT_DELIMETER = 'YYYYMMDD';
export const TIME_FORMAT_WITHOUT_DELIMETER = 'HHmmss';
export const DATETIME_FORMAT_WITHOUT_DELIMETER = DATE_FORMAT_WITHOUT_DELIMETER + ' ' + TIME_FORMAT_WITHOUT_DELIMETER;

export const DateUtil = {
    
    getDate: function(date, format) {

        if ( WebUtil.isNull(date) ) {
            return '';
        } else {

            if ( WebUtil.isNull(format) ) {
                format = DATE_FORMAT;
            }

            if ( typeof date == 'string' ) {
                if ( date.length == 8 ) {
                    return moment(date, DATE_FORMAT_WITHOUT_DELIMETER).format(format);
                } else if ( date.length == 10 ) {
                    return moment(date, DATE_FORMAT).format(format);
                } else {
                    return date;
                }
            } else {
                return moment(date).format(format);
            }            
        }
    },

    getCurrDateTime : function(format) {
        if ( WebUtil.isNull(format) ) {
            format = DATETIME_FORMAT;
        }
        return moment().format(format);
    },

    getShortCurrDateTime : function(format) {
        if ( WebUtil.isNull(format) ) {
            format = SHORT_DATETIME_FORMAT;
        }
        return moment().format(format);
    },

    getCurrDate : function(format) {
        if ( WebUtil.isNull(format) ) {
            format = DATE_FORMAT;
        }
        return moment().format(format);
    },

    getCurrTime : function(format) {
        if ( WebUtil.isNull(format) ) {
            format = TIME_FORMAT;
        }
        return moment().format(format);
    },

    convertDateFormat : function(date) {
        if ( WebUtil.isNull(date) ) {
            return '';
        } else {
            if ( date.length === 8 ) {
                return moment(date, DATE_FORMAT_WITHOUT_DELIMETER).format(DATE_FORMAT);
            } else if ( date.length === 10 ) {
                return moment(date, DATE_FORMAT).format(DATE_FORMAT_WITHOUT_DELIMETER);
            } else {
                return date;
            }
        }
    },

    convertTimeFormat : function(time) {
        if ( WebUtil.isNull(time) ) {
            return '';
        } else {
            if ( time.length === 6 ) {
                return moment(time, TIME_FORMAT_WITHOUT_DELIMETER).format(TIME_FORMAT);
            } else if ( time.length === 8 ) {
                return moment(time, TIME_FORMAT).format(TIME_FORMAT_WITHOUT_DELIMETER);
            } else {
                return time;
            }
        }
    },

    getFormatDate: function(date, format) {
        if ( WebUtil.isNull(date) ) {
            return '';
        } else {
            if ( WebUtil.isNull(format) ) {
                format = DATE_FORMAT;
            }

            if ( date.length === 10 ) {
                date = this.convertDateFormat(date);
            }

            return moment(date, DATE_FORMAT_WITHOUT_DELIMETER).format(format);
        }
    },

    getFormatTime: function(time, format) {
        if ( WebUtil.isNull(time) ) {
            return '';
        } else {
            if ( WebUtil.isNull(format) ) {
                format = TIME_FORMAT;
            }

            if ( time.length === 8 ) {
                time = this.convertTimeFormat(time);
            }

            return moment(time, DATETIME_FORMAT_WITHOUT_DELIMETER).format(format);
        }
    },

    getFormatDateTime: function(dateTime) {
        if ( WebUtil.isNull(dateTime) ) {
            return '';
        } else {
            if ( dateTime.length === 14 ) {
                return moment(dateTime, DATETIME_FORMAT_WITHOUT_DELIMETER).format(DATETIME_FORMAT);
            }
        }
    },

    addDay: function(date, addDate, format) {
        if ( WebUtil.isNull(date) ) {
            return '';
        } else {
            if ( WebUtil.isNull(format) ) {
                format = DATE_FORMAT;
            }

            if ( date.length === 8 ) {
                date = this.convertDateFormat(date);
            }

            return moment(date, DATE_FORMAT_WITHOUT_DELIMETER).add(addDate, 'days').format(format);
        }
    },

    addMonth: function(date, addMonth, format) {
        if ( WebUtil.isNull(date) ) {
            return '';
        } else {
            if ( WebUtil.isNull(format) ) {
                format = DATE_FORMAT;
            }

            if ( date.length === 8 ) {
                date = this.convertDateFormat(date);
            }

            return moment(date, DATE_FORMAT_WITHOUT_DELIMETER).add(addMonth, 'months').format(format);
        }
    },

    isValidTerm: function(frDt, toDt) {
        if ( WebUtil.isNull(frDt) ) {
            return false;
        }
        if ( WebUtil.isNull(toDt) ) {
            return false;
        }

        let strtDt = moment(frDt);
        let endDt  = moment(toDt);

        let diffDay = moment.duration(endDt.diff(strtDt)).days();
        
        if ( diffDay >= 0 ) {
            return true;
        } else {
            return false;
        }
    },

    isValid: function(dt) {
        if ( WebUtil.isNull(dt) ) {
            return false;
        } else {
            if ( dt.length === 8 ) {
                return moment(dt, DATE_FORMAT_WITHOUT_DELIMETER).isValid();
            } else if ( dt.length === 10 ) {
                return moment(dt, DATE_FORMAT).isValid();
            } else {
                return false;
            }
        }
    }

    ,getStndDt: function(div) {

        let fr = this.getCurrDate();
        let to = this.getCurrDate();

        if ( div === WEEK_1 ) {
            fr = this.addDay(to, -7);
        } else if ( div === MONTH_1 ) {
            fr = this.addMonth(to, -1);
        } else if ( div === MONTH_3 ) {
            fr = this.addMonth(to, -3);
        } else if ( div === MONTH_6 ) {
            fr = this.addMonth(to, -6);
        } else if ( div === YEAR_1 ) {
            fr = this.addMonth(to, -12);
        } else if ( div === YEAR_3 ) {
            fr = this.addMonth(to, -36);
        } else if ( div === YEAR_5 ) {
            fr = this.addMonth(to, -60);
        }else {
        }

        return {
            'fr': fr,
            'to': to
        }
    }
    ,isBetween: function(frDt, toDt) {

        if ( WebUtil.isNull(frDt) || WebUtil.isNull(toDt) ) {
            return false;
        }

        let currDt = this.getCurrDate(DATE_FORMAT_WITHOUT_DELIMETER);
        let _frDt  = frDt;
        let _toDt  = toDt;
        if ( frDt.length === 10 ) {
            _frDt = this.convertDateFormat(frDt.trim());
        }

        if ( toDt.length === 10 ) {
            _toDt = this.convertDateFormat(toDt.trim());
        }

        if ( currDt >= _frDt && currDt <= _toDt ) {
            return true;
        } else {
            return false;
        }
    }
}