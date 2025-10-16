// document.write("<script type='text/javascript' src='./common.js'></script>");

// ########################
// - common const
// ########################
const LOAD = {
    NONE: 0,
    PREV: 1,
    NEXT: 2
}

const RANGE = {
    PERIOD: 0,
    DAY: 1,
    WEEK: 2,
    MONTH: 3,
    YEAR: 4
}

const URLS = {
    WEATHER: "/dashboard/nav/weadayhis",
    GENSTATUS: "/dashboard/main/genstatus",
    GENPOWER: "/dashboard/main/genpower",
    IVTGENSTATUS: "/dashboard/main/ivtgenstatus",
    GENCHART: "/dashboard/main/genchart",
    IVTGENCHART: "/dashboard/main/ivtgenchart",
    REFRESHRAW: "/dashboard/detail/ivtrawdetail",
    APPENDRAW: "/dashboard/detail/ivtrawappend",
    REPORTRAW: "/dashboard/detail/ivtrawreport",
    REPORTS: "/dashboard/nav/report"
}

const IDS = {
    WEATHER: "#weadayhis",
    GRADIENT: "#gradient-chart",
    DATATABLE: "#scroll-vertical-datatable",
    MIXED: "#line-column-mixed",
    MULTILINE: "#revenue-chart",
    LOADMODAL: "#staticBackdrop",
    REPORTMODAL: "#reportmodal",

    NAVDATE: "#nowdate",
    GENSTATUS: "#genstatus",
    GENPOWER: "#genpower",
    GENOUTP: "#genstatusoutp",
    GENCAPACITY: "#genstatuscapacity",
    GENTOTALCO2: "#genstatustotalco2",
    TOTALCO2: "#totalco2",

    IVTGENDATE: "#evtdatme",

    GENSTART: "#startDateGen",
    GENEND: "#endDateGen",

    IVTSTART: "#startDateIvt",
    IVTEND: "#endDateIvt",

    RAWSTART: "#startDate",
    RAWEND: "#endDate",

    REPORTSTART: "#reportStart",
    REPORTEND: "#reportEnd",

    BTNREPORT: "#btnReport",
    WORKREPORT: "#workReport",
    STOPREPORT: "#stopReport",

    ZONEGENSTATUS: "#zonegenstatus",
    ZONEIVTGENSTATUS: "#zoneivtgenstatus",
    ZONEGENCHART: "#zonegenchart",
    ZONEIVTGENCHART: "#zoneivtgenchart"

}


// ########################
// - common static class
// ########################

class Comm {

    static Ajax(url, param, zone, entity = null, method = 'post') {
        // 내부에 fetch 를 사용하는 부분에 await 사용.
        // console.log("AsyncAjax : ", url);
        try {
            $.ajax({
                url: url,
                type: method,
                data: param,
                async: true,
                cache: true,
                timeout: 0,
                xhrFields: {
                    responseType: url === URLS.REPORTS ? 'blob' : '' // 응답을 Blob 객체로 받음
                },
                // timeout: 600000
            })
                .done(function (data, status, xhr) {
                    let disposition = xhr.getResponseHeader('Content-Disposition');
                    if (url === URLS.REPORTS || (disposition && disposition.indexOf('attachment') !== -1)) {
                        console.log("URL : ", url);
                        if (zone) zone.responseReport(data, xhr);
                        return;
                    }
                    // console.log("AsyncAjax > request > done : ", status, data, url);
                    // console.log("URL : " + url + " / PARAM : " + param + " / DATA TYPE : " + typeof data);
                    if (zone) zone.response(data);      // 받은 데이터 처리
                    if (entity) entity.process(data);   // 받은 데이터 처리 후 section 별로 추가 처리
                    // 세션 해제되어 요청 데이터에 로그인 정보가 넘어올 경우 페이지 이동(보류)
                    // if (data.indexOf("DOCTYPE") >= 0 && data.indexOf("loginForm")>= -1) {
                    //     location.href = "/login";
                    //     return ;
                    // }
                })
                .fail(function (data, status, xhr) {
                    const now = new Date();
                    console.error("[", now.toLocaleString(), "] ", "AsyncAjax > request > fail : ", status);
                    // alert("async data load fail");
                    // alert 띄워주기 !!!!!
                    if (zone) zone.release();
                    if (entity) entity.release();

                })
                .always(function (data, status, xhr) {
                    data = null;
                    status = null;
                    xhr = null;
                })
                // .always(function (data, status, xhr) {
                //     console.log("AsyncAjax > request > always : ", status);

                // })
                // .then(function (data, status, xhr) {
                //     console.log("AsyncAjax > request > then : ", status);

                // })
                ;
        } catch (e) {
            console.error("COMM ERROR : ", e.message, e.name);
            // alert("data load error");
            if (zone) zone.release();
            if (entity) entity.release();
            return;
        }
    }

    // ajax 를 대체할 비동기 통신 함수.. 테스트 후 정의 및 사용 예정.
    static async Fetch(url, param, response, method = 'post') {

    }
}

class Util {

    // zone - reponse : 받은 데이터를 할당
    // entity - process : 데이터 할당 후 추가 처리
    // 기본적인 것은 zone 만 넘겨서 다 처리할 수 있음(zone 의 response 안에서 다 처리하도록 하면 됨)
    static request(url, param, zone, entity = null) {
        // console.log("request : ", url, param);

        Comm.Ajax(url, param, zone, entity);
    }

    static reqDate(url, pwrno, today, zone, entity = null) {
        // console.log("reqDate : ", url, pwrno, today);

        const param = {
            "pwrno": pwrno,
            "today": today
        };
        Comm.Ajax(url, param, zone, entity);
    }

    static reqRange(url, pwrno, start, end, zone, entity = null) {
        // console.log("reqRange : ", url, pwrno, start, end);

        const param = {
            "pwrno": pwrno,
            "start": start,
            "end": end
        };
        Comm.Ajax(url, param, zone, entity);
    }

    static reqSelRange(url, pwrno, select, start, end, zone, entity = null) {
        // console.log("reqSelRange : ", url, pwrno, select, startId, endId, today);

        // const params = Util.procDate(select, startId, endId, today);
        const param = {
            "pwrno": pwrno,
            "select": select,
            "start": start,
            "end": end
        };
        Comm.Ajax(url, param, zone, entity);

        // return params;
    }

    static reqselDateDirection(url, pwrno, startId, endId, select, date, hour, direction, zone, entity = null) {
        // console.log("reqselDateDirection : ", url, pwrno, select, date, hour, direction);

        // const params = Util.procDate(select, startId, endId, date);
        const param = {
            "pwrno": pwrno,
            "select": select,
            "start": $(startId).val(),
            "end": $(endId).val(),
            "date": date,
            "hour": hour,
            "direction": direction
        };
        Comm.Ajax(url, param, zone, entity);
    }

    static reqReport(url, pwrno, params, dataType, zone) {
        // const params = Util.procDate(RANGE.PERIOD, startId, endId, today);
        const param = {
            "pwrno": pwrno,
            "reportStart": params[1],
            "reportEnd": params[2],
            "dataType": dataType
        };
        Comm.Ajax(url, param, zone, null);
    }

    // static reqReport(url, pwrno, startId, endId, dataType, today, zone) {
    //     const params = Util.procDate(RANGE.PERIOD, startId, endId, today);
    //     const param = {
    //         "pwrno": pwrno,
    //         "reportStart": params[1],
    //         "reportEnd": params[2],
    //         "dataType": dataType
    //     };
    //     Comm.Ajax(url, param, zone, null);
    // }

    // 배열을 리턴하도록 해서 다음에 실행될 함수의 파라미터로 사용.
    static procDate(select, start, end, today, modified = true) {
        // console.log("Util - procDate");
        let now = new Date(today);
        let strStart = "", strEnd = "";
        switch (select) {
            case RANGE.PERIOD: // 사용자 선택
                let startDate = new Date($(start).val());
                let endDate = new Date($(end).val());
                if (startDate > endDate) {
                    alert("시작일이 종료일보다 클 수 없으므로 종료일로 설정합니다.");
                    startDate = endDate;
                }

                if (now < startDate || now < endDate) {
                    alert("시작일이나 종료일이 오늘 날짜보다 클 수 없으므로 오늘 날짜로 설정합니다.");
                    startDate = endDate = now;
                }

                const diffDate = (endDate.getTime() - startDate.getTime()) / (24 * 60 * 60 * 1000);
                if (diffDate <= 0) select = 1;
                else if (diffDate < 7) select = 2;
                else if (diffDate < 184) select = 3;
                else select = 4;

                strStart = startDate.toISOString().slice(0, 10);
                strEnd = endDate.toISOString().slice(0, 10);
                break;
            case RANGE.DAY:
            case RANGE.WEEK:
            case RANGE.MONTH:
            case RANGE.YEAR:
                if (select === RANGE.DAY) {
                    strStart = now.toISOString().slice(0, 10);
                }
                else if (select === RANGE.WEEK) {
                    let week = new Date(today);
                    week.setDate(now.getDate() - 6);
                    strStart = week.toISOString().slice(0, 10);
                }
                else if (select === RANGE.MONTH) {
                    strStart = now.toISOString().slice(0, 8) + '01';
                }
                else if (select === RANGE.YEAR) {
                    strStart = now.toISOString().slice(0, 5) + '01-01';
                }

                strEnd = now.toISOString().slice(0, 10);
                break;
            default:
                alert("선택할 수 없는 기능입니다.");
                break;
        }

        // console.log("TODAY : " + today);
        // console.log("START STRING : " + strStart);
        // console.log("END STRING : " + strEnd);

        if (modified) {
            $(start).val(strStart);
            $(end).val(strEnd);
        }

        return [select, strStart, strEnd];
    }

    static compareMonth(prev, next) {
        const prevDate = new Date(prev);
        const nextDate = new Date(next);
        return nextDate.getMonth() - prevDate.getMonth();
    }
}

// modal 을 static 으로 정의해서 사용해보자 !!
// IDS.LOADMODAL
// process 에서 modal 을 어떻게 처리하는지 확인 필요
// 전체가 LOAD 다 된 후에 MODAL 을 hide 할 수 있는 방법을 찾아보자 !! - 지금은 table 에 국한되어 있어서 테이블이 로드 다되면 다른 곳이 로드되지 않아도 LOAD MODAL 이 사라짐... ㅠ
// 파라미터로 어떤 값을 받아야 되고 어떻게 처리를 해야 되는지
// 클래스로 제작해서 update 를 + 카운팅하고 response 를 - 카운팅 해서 0이 되면 hide 를 할지.. 
// 초기 LOAD 인지 확인도 필요(bInit), 초기로드가 아니면 MODAL 을 띄울 필요가 없음.(발전소 변경이나 리프레쉬)
// 

// showModal(entity) {
//     $(this.modal).modal('show');
//     setTimeout(function () {
//         if (entity.table.loading === false) {
//             // console.log("showmodal");
//             entity.hideModal(entity);
//         }
//     }, 500);
// }

// hideModal(entity) {
//     $(this.modal).modal('hide');
//     // console.log("HIDE MODAL : ", $(this.modal).css('display'));
//     if ($(this.modal).css('display') === 'block') {
//         setTimeout(function () {
//             // console.log("hidemodal");
//             entity.hideModal(entity);
//         }, 500);
//     }
// }

// class LoadModal {
//     count = 0;


// }

// chart 는 apexcharts 클래스가 이미 정의되어 있어서 별로 클래스 정의하지 않음. section 별로 data 가공해서 넣는 부분 만들거 아니면 필요 없음.

// ########################
// - common module class
// ########################

// common div module
class Zone {

    constructor(id) {
        this.id = id;
    }

    response(data) {
        if (data && data.indexOf("DOCTYPE") === -1) {
            $(this.id).replaceWith(data);
        }
    }

    release() {

    }
}

// common scrolling table module
class Table {

    constructor(id, option, bScrolling = false, entity = null) {
        this.id = id;
        this.table = new DataTable(id, option);
        $(".dataTables_length select").addClass("form-select form-select-sm");
        $(".dataTables_length label").addClass("form-label");

        this.data = null;
        this.focusSearch = false;
        this.loading = false;
        this.entity = entity;
        if (bScrolling) {
            this.searching(entity);
            this.scrolling(entity);
        }
    }

    convert(datas) {
        // 자식 클래스에서 오버라이딩
        // 사용하는 곳마다 받는 데이터가 다르기 때문에 오버라이딩 필수.
    }

    // refresh
    refresh(data) {
        // console.log("datatable refresh");
        this.table.clear();
        if (!data) return;

        let datas, count = 1;
        try {
            [datas, count] = this.convert(data);
            // object 그대로 넣고 보는 방법 - 안됨 !!!
            this.data = datas;
            this.table.rows.add(datas);
            this.table.columns.adjust().draw();
        } catch (e) {
            console.error("TABLE ERROR : ", e.message, e.name);
            return;
        }

        return count;
    }

    // append
    append(data) {
        // console.log("datatable append");
        if (!data) return;

        let datas, count = 1;
        try {
            [datas, count] = this.convert(data);
            // this.table.rows.add(datas).draw(false);
            this.table.rows.add(datas);
            this.table.columns.adjust().draw();
        } catch (e) {
            console.error("TABLE ERROR : ", e.message, e.name);
            return;
        }

        return count;
    }

    g // ----- scrolling table method -----
    get loading() { return this._loading; }
    set loading(value) { this._loading = value; }
    get focusSearch() { return this._focusSearch; }
    set focusSearch(value) { this._focusSearch = value; }

    // 스크롤 위치 변경 함수 정의할 것.
    scrollPos(direction) {
        const scrollHeight = $('.dataTables_scrollBody').prop('scrollHeight');
        const height = $('.dataTables_scrollBody').height();
        const position = (direction === LOAD.NEXT ? (scrollHeight - height - 2) : 1);
        $('.dataTables_scrollBody').scrollTop(position);
    }

    // - 이벤트 함수도 콜백함수이므로 자기 자신의 멤버변수를 사용할 수 없음.
    searching(entity) {
        // $(document).ready(function() {
        $('.form-control-sm').focus(function () {
            if (entity)
                entity.table.focusSearch = true;
            // this.focusSearch = true;
            // console.log("search focus : ", entity.table.focusSearch);
            // console.log("table focusSearch : ", this.focusSearch, " / ", entity.table.focusSearch);
        });

        $('.form-control-sm').blur(function () {
            if (entity)
                entity.table.focusSearch = false;
            // this.focusSearch = false;
            // console.log("search blur : ", entity.table.focusSearch);
            // console.log("table focusSearch : ", this.focusSearch, " / ", entity.table.focusSearch);
        });
        // });
    }

    // scroll event - top / bottom
    scrolling(entity) {
        // $(document).ready(function() {
        $('.dataTables_scrollBody').scroll(function () {
            const scrolltop = $('.dataTables_scrollBody').scrollTop();
            const clientHeight = $('.dataTables_scrollBody').prop('clientHeight');
            // const height = $('.dataTables_scrollBody').height();
            const scrollHeight = $('.dataTables_scrollBody').prop('scrollHeight');
            // console.log("table focusSearch : ", this.focusSearch, " / ", entity.table.focusSearch);
            // console.log("Table - scrolling : ", scrolltop, " / ", clientHeight, " / ", height, " / ",  scrollHeight, " / ", entity.table.loading, entity.table.focusSearch, entity);
            if ((scrolltop + clientHeight + 1) >= scrollHeight && entity.table.loading == false) {
                // console.log("Table - scrolling(NEXT) : ", scrolltop, " / ", entity.table.loading," / ",  scrollHeight);
                if (entity && entity.table.focusSearch === true) {
                    return;
                }
                // request 를 구문이 들어가야됨.
                // 파라미터를 받아서 함수를 호출할 수 있도록 해야 되는데.. 어떻게 해야될지 생각해보기..
                // console.log("Table - scrolling(NEXT - append) : ", scrolltop, " / ", entity," / ",  scrollHeight);
                if (entity) entity.append(LOAD.PREV); // parameter 를 할당할 수 있어야 하나.. entity 내부에 멤버변수로 설정을 해야 하나..
            }

            if (scrolltop === 0 && entity.table.loading == false) {
                // console.log("Table - scrolling(PREV) : ", scrolltop, " / ", entity.table.loading," / ",  scrollHeight);
                if (entity && entity.table.focusSearch === true) {
                    return;
                }

                // console.log("Table - scrolling(PREV - append) : ", scrolltop, " / ", entity," / ",  scrollHeight);
                if (entity) entity.append(LOAD.NEXT);
            }
        });
        // });
    }
}


// ########################
// - page module class
// ########################

class IvtGenTable extends Table {

    convert(datas) {
        let result = [];
        for (const data of datas) {
            //            console.log("CONVERT TABLE DATA : ", data, " / ", typeof data);
            result.push([
                data.pwrnm,
                data.stationno,
                data.inp ? data.inp.toLocaleString() : 0,
                data.outp ? data.outp.toLocaleString() : 0,
                data.gentoday ? data.gentoday.toLocaleString() : 0,
                data.genaccm ? data.genaccm.toLocaleString() : 0
            ]);
        }

        return [result, null];
    }
}

// detail 은 요청 시에 hour 도 요청해야 되는 사용자가 존재함(인버터 개수가 10개 이상인 사용자)
// Section 에서 hour 까지 파라미터로 넣어서 update 하도록 제작해야 함.
// module 로 import 가 되는 경우 main 과 detail 을 나누어서 정의하도록 수정.
class DetailTable extends Table {

    convert(datas) {
        let count = datas.count;
        let result = [];
        // let ivts = [];
        for (const data of datas.raws) {
            // const offset = data.pwrnm + data.stationno;
            // if (ivts.indexOf(offset) < 0) {
            //     ivts.push(offset);
            //     // console.log("convert offset : ", offset);
            // }
            // // const station = parseInt(data.stationno);
            // // if (count < station)
            // //     count = station;

            result.push([
                data.pwrnm,
                data.stationno,
                data.evtdatme,
                data.inv,
                data.ina,
                data.inp ? data.inp.toLocaleString() : 0,
                data.outv,
                data.outa,
                data.outp ? data.outp.toLocaleString() : 0,
                data.pft,
                data.tpg ? data.tpg.toLocaleString() : 0,
                data.cpg ? data.cpg.toLocaleString() : 0,
                data.inverr,
                data.ec
            ]);
        }

        if (datas.raws.length < 13) {
            for (let i = 0; i < 13 - datas.raws.length; i++) {
                result.push([
                    '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-'
                ]);
            }
        }

        return [result, count];
    }
}

// status - genstatus(div), genpower(div), gradient, url - 2
// ivtstatus - datatable, html, url - 1
// chart - mixed, date, url - 1 
// ivtchart - multiline, date, url - 1
// detail - datatable, report, url - 2

// ########################
// - page section class
// ########################

class Section {
    // zoneId = null;

    constructor() {

    }

    // setZone(visible = false) {
    //     if (!this.zoneId)
    //         return;

    //     if (!visible) {
    //         $(this.zoneId).show();
    //         $(this.zoneId + "_spin").hide();
    //     }
    //     else {
    //         $(this.zoneId).hide();
    //         $(this.zoneId + "_spin").show();
    //     }
    // }

    release() {
        // this.setZone(false);
    }
}

class Report {

    constructor(today) {
        this.report = IDS.REPORTMODAL;
        this.toggleReport();
    }

    reportModal() {
        $(this.report).modal('show');
    }

    toggleReport(working = false) {
        $(IDS.BTNREPORT).attr("disabled", working);
        if (working) {
            $(IDS.WORKREPORT).show();
            $(IDS.STOPREPORT).hide();
        }
        else {
            $(IDS.WORKREPORT).hide();
            $(IDS.STOPREPORT).show();
        }
    }

    reports(pwrno, dataType, today) {
        // 3개월 이상의 데이터 요청 시 alert 띄우고 리턴
        // - 월별로 3개월 계산하여 체크하기가 어려움.. 100일 이상의 기간 일 경우 alert 띄우는 것으로 하는게 나을듯
        const params = Util.procDate(RANGE.PERIOD, IDS.REPORTSTART, IDS.REPORTEND, today);
        if (params[0] == 4) {
            alert('6개월(약 180일) 이상의 데이터는 추출할 수 없습니다.\r\n' + '기간을 분할하여 추출 바랍니다.');
            return;
        }

        this.toggleReport(true);
        Util.reqReport(URLS.REPORTS, pwrno, params, dataType, this);
        // Util.reqReport(URLS.REPORTS, pwrno, IDS.REPORTSTART, IDS.REPORTEND, dataType, today, this);
    }

    responseReport(data, xhr) {
        this.toggleReport(false);
        if (xhr.readyState == 4 && xhr.status == 200) {
            let disposition = xhr.getResponseHeader('Content-Disposition');
            let filename;
            if (disposition && disposition.indexOf('attachment') !== -1) {
                let filenameRegex = /filename[^;=\n]*=((['"]).*?\2|[^;\n]*)/;
                let matches = filenameRegex.exec(disposition);
                if (matches != null && matches[1]) filename = matches[1].replace(/['"]/g, '');
            }
            // let blob = new Blob([data]);
            let link = document.createElement('a');
            link.href = window.URL.createObjectURL(data);
            link.download = filename;
            link.click();
        }
        else {
            alert("보고서 다운로드에 실패 하였습니다.");
        }
    }

    release() {
        this.toggleReport();
    }
}

class Weather extends Section {

    constructor(today) {
        super();
        this.zone = new Zone(IDS.WEATHER);
        this.today = today;
    }

    get today() { return this._today; }
    set today(value) { this._today = value; }

    update(pwrno) {
        const param = { "pwrno": pwrno };
        Util.request(URLS.WEATHER, param, this.zone, this);
    }

    process(data) {
        // console.log("Weather - process : ", data);
        let dateVal = $(IDS.NAVDATE).val() + "";
        this.today = dateVal.substr(0, 4) + '-' + dateVal.substr(4, 2) + '-' + dateVal.substr(6, 2);
    }
}


class GenStatus extends Section {
    // 기본 상속 파라미터에 추가로 필요한 파라미터 id 를 받아서 처리.
    constructor(id, option) {
        super();
        this.chart = new ApexCharts(document.querySelector(id), option);
        this.chart.render();
        // this.zoneId = IDS.ZONEGENSTATUS;
        this.status = new Zone(IDS.GENSTATUS);
        this.power = new Zone(IDS.GENPOWER);
    }

    update(pwrno, today) {
        // this.pwrNo = pwrno;
        // this.today = today;
        Util.reqDate(URLS.GENSTATUS, pwrno, today, this.status, this);
        Util.reqDate(URLS.GENPOWER, pwrno, today, this.power, this);
        // this.setZone(false);
    }

    updateChart(outp, capacity) {
        if (!outp || !capacity)
            return;

        const value = [outp > 0 ? outp / capacity * 100 : 0];
        this.chart.updateSeries(value);

        const label = outp >= 1000 ? outp.toLocaleString() : outp.toString();
        const labels = {
            plotOptions: {
                radialBar: {
                    dataLabels: {
                        value: {
                            formatter: function (e) {
                                return label + " kW"
                            }
                        }
                    }
                }
            }
        }
        this.chart.updateOptions(labels, true);
    }

    process(data) {
        // 여기는 replaceWith 로 div 를 교체하기 때문에 data 가 필요 없지만.. 다른 클래스는 data 가 필요함.(ajax 정의 data 를 받는 것으로 되어 있음)
        // 파라미터로 받아도 되지만 현재 영역에서만 사용할 것들이라 바로 적용.. 추후 클래스를 더 세분화하게 되면 파라미터로 받을지 고려해볼 것
        const outp = parseFloat($(IDS.GENOUTP).val()).toFixed(2);                              // recv outp
        const capacity = parseFloat($(IDS.GENCAPACITY).text().replace(',', ''));    // recv capacity
        this.updateChart(outp, capacity);

        const totalco2 = parseFloat($(IDS.GENTOTALCO2).val());      // recv totalco2
        $(IDS.TOTALCO2).text(totalco2.toLocaleString());            // display totalco2
        // this.setZone(true);
    }
}

class IvtGenStatus extends Section {

    constructor(id, option, modal) {
        super();
        this.table = new IvtGenTable(id, option);
        this.modal = modal;
        this.bInit = false;
    }

    showModal(entity) {
        $(this.modal).modal('show');
        setTimeout(function () {
            if (entity.table.loading === false) {
                // console.log("showmodal");
                entity.hideModal(entity);
            }
        }, 500);
    }

    hideModal(entity) {
        $(this.modal).modal('hide');
        // console.log("HIDE MODAL : ", $(this.modal).css('display'));
        if ($(this.modal).css('display') === 'block') {
            setTimeout(function () {
                // console.log("hidemodal");
                entity.hideModal(entity);
            }, 500);
        }
    }

    update(pwrno, today, bInit) {
        this.table.loading = true;
        Util.reqDate(URLS.IVTGENSTATUS, pwrno, today, this);
        if (bInit === false) this.bInit = false;
        if (this.bInit === false) {
            this.bInit = true;
            this.showModal(this);
        }
    }

    response(data) {
        // console.log("IvtGenStatus - response");
        if (data && typeof data === 'object') {
            this.table.refresh(data);
            this.process(data);
        }

        this.table.loading = false;
        // console.log("1");
        this.hideModal(this);
    }

    process(data) {
        // console.log("IvtGenStatus - process");
        // console.log(typeof data);
        // console.log(data);
        if (!data || data.length <= 0)
            return;

        // console.log("IvtGenStatus - process after");
        let date = data[0].evtdatme;
        for (const item of data) {
            if (date < item.evtdatime)
                date = item.evtdatime;
        }
        $(IDS.IVTGENDATE).text(date);
    }

    release() {
        // console.log("IvtGenStatus - release");
        this.table.loading = false;
        // console.log("2");
        this.hideModal(this);
    }
}

class GenChart extends Section {

    constructor(id, option) {
        super();
        this.chart = new ApexCharts(document.querySelector(id), option);
        this.chart.render();
        this.select = RANGE.DAY;
    }

    get select() { return this._select; }
    set select(value) { this._select = value; }

    update(pwrno, select, today) {
        this.select = select;
        const params = Util.procDate(select, IDS.GENSTART, IDS.GENEND, today);
        Util.reqSelRange(URLS.GENCHART, pwrno, params[0], params[1], params[2], this);
        // let param = Util.reqSelRange(URLS.GENCHART, pwrno, this.select, IDS.GENSTART, IDS.GENEND, today, this);
    }

    // annotation link 를 만들어서 click 에 할당하면 어떻게 될까?

    updateAnnotation(data) {
        this.chart.clearAnnotations();
        if (data.mapWeather.length <= 0)
            return;

        for (const [key, value] of Object.entries(data.mapWeather)) {
            let point = {
                x: key,
                click: '',
                marker: {
                    size: 0
                },
                image: {
                    path: value,
                    width: 18,
                    height: 18,
                    offsetX: 0,
                    offsetY: 301
                }
            };
            // console.log("POINT : ", key, value);
            this.chart.addPointAnnotation(point);
        }

        // const keys = Object.keys(data.mapChart);
        // const size = keys.length;
        // let pointList = [];
        // this.chart.clearAnnotations();
        // for (const key of keys) {
        //     let point = {
        //         x : key,
        //         // yAxisIndex: 0,
        //         // seriesIndex: 0,
        //         // mouseEnter: undefined,
        //         // mouseLeave: undefined,
        //         // click: undefined,
        //         marker : {
        //             size : 0
        //         },
        //         image : {
        //             path : '../images/weather/sun.svg',
        //             width : 20,
        //             height : 20,
        //             offsetX : 0,
        //             offsetY : 306
        //         }
        //     };
        //     this.chart.addPointAnnotation(point);
        //     // points.push(point);
        // }

        // this.chart.addPointAnnottaion({points : pointList});
    }

    updateCategories(data) {
        const labels = {
            xaxis: {
                // labels : {
                //     offsetY : 6,
                //     rotate : 0,
                //     rotateAlways : false, 
                //     // hideOverlappingLabels : true,
                //     showDuplicates : true,
                //     trim : true
                // },
                categories: Object.keys(data.mapChart)
            }
        };
        this.chart.updateOptions(labels, true);
    }

    updateLabels(data) {
        const labels = { labels: Object.keys(data.mapChart) };
        this.chart.updateOptions(labels, true);
    }


    // updateTooltip(data) {
    //     const keys = data.mapChart[0];
    //     let tooltip = {
    //         tooltip: {
    //             y: {
    //                 formatter: function (y) {
    //                     if (typeof y !== "undefined") {
    //                         let value = y.toFixed(2);
    //                         if (y >= 1000) value = value.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
    //                         return value + (key.length === 7 ? " MWh" : " kWh");
    //                     }
    //                     return y;
    //                 }
    //             }
    //         },
    //     };
    //     this.chart.updateOptions(tooltip, true);
    // }

    updateTooltip(select) {
        let startDate = new Date($(IDS.GENSTART).val());
        let endDate = new Date($(IDS.GENEND).val());
        const diffDate = (endDate.getTime() - startDate.getTime()) / (24 * 60 * 60 * 1000);
        if (diffDate > 184) select = 4;
        // axis 의 값의 길이가 7자리(ex - 2024-04)이면 단위를 MWh 로 변경하면 될듯
        // formatter : function 의 파라미터로 axis 값을 받을 수 있는지 찾아보고 가능하면.. 가능해도.. label 이 내부적으로 tooltip 보다 늦게 호출된다면 데이터가 맞지 않게 됨.
        // console.log("CHART SELECT : ", this.select);
        let tooltip = {
            tooltip: {
                y: {
                    formatter: function (y) {
                        if (typeof y !== "undefined") {
                            let value = y.toFixed(2);
                            if (y >= 1000) value = value.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
                            return value + (select === 4 ? " MWh" : " kWh");
                        }
                        return y;
                    }
                }
            },
        };
        this.chart.updateOptions(tooltip, true);
    }

    updateSeries(data) {
        this.chart.resetSeries();
        const series = [
            {
                // name: "발전량(Bar)",                       // parameter
                // type: "column",
                data: Object.values(data.mapChart)
            },
            {
                // name: "발전량(Line)",                        // parameter
                // type: "line",
                data: Object.values(data.mapChart)
            }
        ];
        //        console.log("SERIES : ", series);
        this.chart.updateSeries(series);
    }

    updateChart(data) {
        // console.log("GenChart - updateChart");
        // this.updateCategories(data);
        this.updateAnnotation(data);
        this.updateLabels(data);
        this.updateTooltip(this.select);
        this.updateSeries(data);
    }

    response(data) {
        // console.log("GenChart - response");
        if (data && typeof data === 'object')
            this.updateChart(data);
    }
}

class IvtGenChart extends Section {

    constructor(id, option) {
        super();
        this.chart = new ApexCharts(document.querySelector(id), option);
        this.chart.render();
        this.select = RANGE.DAY;
    }

    get select() { return this._select; }
    set select(value) { this._select = value; }

    update(pwrno, select, today) {
        this.select = select;
        const params = Util.procDate(select, IDS.IVTSTART, IDS.IVTEND, today);
        Util.reqSelRange(URLS.IVTGENCHART, pwrno, params[0], params[1], params[2], this);
        // const param = Util.reqSelRange(URLS.IVTGENCHART, pwrno, this.select, IDS.IVTSTART, IDS.IVTEND, today, this);
        // if (select > 0)
        //     this.select = param[0];
    }

    updateAnnotation(data) {
        this.chart.clearAnnotations();
        if (data.mapWeather.length <= 0)
            return;

        for (const [key, value] of Object.entries(data.mapWeather)) {
            let point = {
                x: key,
                marker: {
                    size: 0
                },
                image: {
                    path: value,
                    width: 18,
                    height: 18,
                    offsetX: 0,
                    offsetY: 289
                }
            };
            this.chart.addPointAnnotation(point);
        }

        // const keys = data.listAxis;
        // const size = keys.length;
        // let pointList = [];
        // this.chart.clearAnnotations();
        // for (const key of keys) {
        //     let point = {
        //         x : key,
        //         marker : {
        //             size : 0
        //         },
        //         image : {
        //             path : '../images/weather/sun.svg',
        //             width : 20,
        //             height : 20,
        //             offsetX : 0,
        //             offsetY : 294
        //         }
        //     };
        //     this.chart.addPointAnnotation(point);
        // }        
    }

    updateLabels(data) {
        const labels = {
            xaxis: {
                categories: data.listAxis,
            }
        };
        this.chart.updateOptions(labels, true);
    }

    updateTooltip(select) {
        let startDate = new Date($(IDS.IVTSTART).val());
        let endDate = new Date($(IDS.IVTEND).val());
        const diffDate = (endDate.getTime() - startDate.getTime()) / (24 * 60 * 60 * 1000);
        if (diffDate > 184) select = 4;
        // console.log("IVTCHART SELECT : ", this.select);
        let tooltip = {
            tooltip: {
                y: {
                    formatter: function (y) {
                        if (typeof y !== "undefined") {
                            return y.toFixed(2) + (select === 4 ? " MWh" : " kWh");
                        }
                        return y;
                    }
                }
            },
        };
        this.chart.updateOptions(tooltip, true);
    }

    updateSeries(data) {
        this.chart.resetSeries();
        let mapPwrnm = new Map();
        for (const [key, value] of Object.entries(data.mapIvtPwrnm)) {
            mapPwrnm.set(key, value);
        }

        let series = [];
        for (const [key, value] of Object.entries(data.mapIvtChart)) {
            const pwrnm = mapPwrnm.get(key);
            series.push({ name: pwrnm, data: Object.values(value) });
        }

        this.chart.updateSeries(series);
        if (mapPwrnm) {
            mapPwrnm.clear();
        }

    }

    updateChart(data) {
        // console.log("IvtGenChart - response");
        // if (!data || typeof data !== 'object')
        //     return;

        this.updateAnnotation(data);
        this.updateLabels(data);
        this.updateTooltip(this.select);
        this.updateSeries(data);
    }

    response(data) {
        // console.log("IvtGenChart - response");
        if (data && typeof data === 'object')
            this.updateChart(data);
    }
}

class RawDetail extends Section {

    constructor(id, option, modal, date, hour) {
        super();
        this.table = new DetailTable(id, option, true, this);
        this.modal = modal;
        // this.report = IDS.REPORTMODAL;
        this.date = date;
        this.hour = hour;
        this.limitDate = date;
        this.limitHour = hour;

        // this.start = IDS.RAWSTART;
        // this.end = IDS.RAWEND;
        this.select = RANGE.DAY;
        this.direction = LOAD.NONE;
        this.pwrno = 0;
        this.count = 0;
        //        this.toggleReport();
    }

    get select() { return this._select; }
    set select(value) { this._select = value; }

    showModal(entity) {
        $(this.modal).modal('show');
        setTimeout(function () {
            if (entity) {
                if (entity.table.loading === false) {
                    // console.log("3");
                    entity.hideModal(entity);
                }
            }
        }, 500);
    }

    hideModal(entity) {
        $(this.modal).modal('hide');
        // console.log("HIDE MODAL : ", $(this.modal).css('display'));
        if ($(this.modal).css('display') === 'block') {
            setTimeout(function () {
                // console.log("4");
                entity.hideModal(entity);
                // }
            }, 500);
        }
    }

    update(pwrno, select, today, bInit = true) {
        // console.log("RawDetail - update");

        const params = Util.procDate(select, IDS.RAWSTART, IDS.RAWEND, today);
        //        console.log("RawDetail : ", pwrno, select, today, params);
        if (this.pwrno === pwrno && this.count > 0 && params[2] === this.date) {
            let hour = Number(this.table.data.at(0).at(2).substr(11, 2));
            if (this.hour === -1 || (this.hour > 0 && this.hour === hour)) {
                this.pwrno = pwrno;
                this.select = select;
                console.log("RawDetail - update request same date");
                this.showModal(this);
                return;
            }
        }

        this.pwrno = pwrno;
        this.select = select;
        this.direction = LOAD.NONE;
        this.date = today;
        this.hour = -1;
        // this.hour = pwrno > 0 ? -1 : 21;
        // if (this.hour > 0) this.hour = 21;
        this.table.loading = true;
        // const params = Util.procDate(select, IDS.IVTSTART, IDS.IVTEND, today);
        Util.reqSelRange(URLS.REFRESHRAW, pwrno, params[0], params[1], params[2], this);
        // const params = Util.reqSelRange(URLS.REFRESHRAW, pwrno, select, this.start, this.end, today, this);
        this.limitDate = params[2];
        this.limitHour = this.hour;
        // limit date 가 today 와 비교했을때 월이 빠르면 메시지 띄워주기
        this.showModal(this);
        // console.log(this.limitDate, ' / ', this.date);
        if (Util.compareMonth(this.limitDate, this.date)) {
            alert("이전 데이터 로드중입니다.\r\n" +
                "이전 데이터 로드 시 데이터 양에 따라 다소 시간이 더 소요될 수 있습니다.");
        }
    }

    appendCheck(direction, passMonth = false) {
        // console.log("RawDetail - appendCheck");

        // passMonth 가 true 이면 앞달의 마지막날(21시) or 뒷달의 첫째날로 검색을 해야함.
        // 
        let result = [false, false];
        if (direction === LOAD.PREV) {
            const start = $(IDS.RAWSTART).val();
            // console.log("appendCheck : ", start, " / ", this.date);
            if (this.date <= start && this.hour == -1) {
                console.log("rawdetail append - currentDate smaller than startDate");
                result[0] = true;
                return result;
            }

            if (this.date < start) {
                result[0] = true;
                return result;
            }

            if (this.date <= start && this.hour <= 5) {
                console.log("rawdetail append - currentDate smaller than startDate(feat.hour)");
                result[0] = true;
                return result;
            }

            if (passMonth) {
                console.log("PREV PASS : ", this.date);
                let date = new Date(this.date);
                date.setDate(0);
                if (date < start) {
                    this.date = start;
                    this.hour = 5;
                    result[0] = true;
                    return result;
                }
                this.date = date.toISOString().slice(0, 10);
            }
            else if (this.hour === -1 || this.hour <= 5) {
                let date = new Date(this.date);
                const compareDate = new Date(this.date);
                date.setDate(date.getDate() - 1);
                if (compareDate.getMonth() !== date.getMonth())
                    result[1] = true;

                this.date = date.toISOString().slice(0, 10);
                if (this.hour !== -1)
                    this.hour = 19;
            }
            else {
                this.hour -= 1;
            }
        }
        else if (direction === LOAD.NEXT) {
            if (this.date >= this.limitDate && this.hour == -1) {
                console.log("rawdetail append - currentDate greater than endDate");
                result[0] = true;
                return result;
            }

            if (this.date > this.limitDate) {
                result[0] = true;
                return result;
            }

            if (this.date >= this.limitDate && this.hour >= this.limitHour) {
                console.log("rawdetail append - currentDate greater than startDate(feat.hour)");
                result[0] = true;
                return result;
            }

            // passMonth
            if (passMonth) {
                console.log("NEXT PASS : ", this.date);
                let current = new Date(this.date);
                let date = new Date(current.getFullYear(), current.getMonth() + 1, 1);
                if (date > this.limitDate) {
                    this.date = this.limitDate;
                    this.hour = this.limitHour;
                    result[0] = true;
                    return result;
                }
                this.date = date.toISOString().slice(0, 10);
            }
            else if (this.hour === -1 || this.hour >= 19) {
                let date = new Date(this.date);
                date.setDate(date.getDate() + 1);
                this.date = date.toISOString().slice(0, 10);
                if (this.hour != -1)
                    this.hour = 5;
            }
            else {
                this.hour += 1;
            }
        }

        return result;
    }

    append(direction, passMonth = false) {
        // console.log("RawDetail - append direction : ", direction);
        this.table.loading = true;
        this.direction = direction;
        // 여기 아래부터 리턴값이 있는 함수로 따로 빼서 정의

        const result = this.appendCheck(this.direction, passMonth);
        if (result[0]) {
            // this.table.clear();
            this.table.loading = false;
            // console.log("5");
            this.hideModal(this);
            return;
        }

        // pwrNo 가 있으면 할당하고 없으면 첫번째 발전소로 기본값 할당.
        let pwrno = localStorage.getItem("pwrNo");
        if (!pwrno) pwrno = 1;
        // console.log("RawDetail - append pwrNo : ", pwrno);
        Util.reqselDateDirection(URLS.APPENDRAW, pwrno, IDS.RAWSTART, IDS.RAWEND, this.select, this.date, this.hour, this.direction, this);
        this.showModal(this);
        if (result[1]) {
            alert("이전 데이터 로드중입니다.\r\n" +
                "이전 데이터 로드 시 데이터 양에 따라 다소 시간이 더 소요될 수 있습니다.");
        }

        if (this.table.loading === false) {
            // console.log("6");
            this.hideModal(this);
        }
    }

    // reportModal() {
    //     $(this.report).modal('show');
    // }

    // toggleReport(working = false) {
    //     $(IDS.BTNREPORT).attr("disabled", working);
    //     if (working) {
    //         $(IDS.WORKREPORT).show();
    //         $(IDS.STOPREPORT).hide();
    //     }
    //     else {
    //         $(IDS.WORKREPORT).hide();
    //         $(IDS.STOPREPORT).show();
    //     }
    // }

    // reports(pwrno, dataType, today) {
    //     this.toggleReport(true);
    //     Util.reqReport(URLS.REPORTS, pwrno, IDS.REPORTSTART, IDS.REPORTEND, dataType, today, this);
    // }

    // report 는 비동기 요청이 아님. 파일을 요청하는 부분이라 resonse 가 없음
    report(pwrNo, today) {
        // console.log("RawDetail - report");
        // const start = $(IDS.RAWSTART).val();
        // const end = $(IDS.RAWEND).val();
        const params = Util.procDate(RANGE.PERIOD, IDS.RAWSTART, IDS.RAWEND, today);
        if (params[0] == 4) {
            alert('6개월(약 180일) 이상의 데이터는 추출할 수 없습니다.\r\n' + '기간을 분할하여 추출 바랍니다.');
            return;
        }

        // this.toggleReport(true);
        // Util.reqReport(URLS.REPORTS, pwrno, params, dataType, this);

        if (confirm("시작일 : " + params[1] + " / 종료일 : " + params[2] +
            "\r\n선택된 날짜로 발전 보고서 파일을 생성 및 다운로드 하시겠습니까?\r\n" +
            "(파일 생성 시 데이터의 양에 따라 많은 시간이 소요될 수 있습니다.)") === false) {
            return;
        }

        console.log("report - PWR NO : ", pwrNo);
        this.reportPost(pwrNo, params[1], params[2]);
        // this.reportPost(pwrNo, start, end);
    }

    reportPost(pwrNo, startDate, endDate, url = URLS.REPORTRAW) {
        let form = document.createElement('form');
        form.setAttribute('id', 'reportform');

        let pwr = document.createElement('input');
        pwr.setAttribute('type', 'hidden');
        pwr.setAttribute('name', 'pwrno');
        pwr.setAttribute('value', pwrNo);
        form.appendChild(pwr);

        let start = document.createElement('input');
        start.setAttribute('type', 'hidden');
        start.setAttribute('name', 'start');
        start.setAttribute('value', startDate);
        form.appendChild(start);

        let end = document.createElement('input');
        end.setAttribute('type', 'hidden');
        end.setAttribute('name', 'end');
        end.setAttribute('value', endDate);
        form.appendChild(end);

        form.setAttribute('method', 'post');
        form.setAttribute('action', url);
        document.body.appendChild(form);
        form.submit();

        document.body.removeChild(form);

        // var temp = document.getElementById('reportform');
    }

    response(data) {
        // console.log("RawDetail - response");
        // 해당 월을 검색할 수 있는 테이블 자체가 없을 경우
        // console.log('response : ', data); 

        if (data && data.raws.length === 1 && data.raws[0].pwrnm.length === 0) {
            // 시작일, 설치일, 종료일
            const date = data.raws[0].evtdatme.slice(0, 10);
            const start = $(IDS.RAWSTART).val();
            const end = $(IDS.RAWEND).val();
            if (date.indexOf(end) > -1) {
                alert("데이터가 없습니다.");
                if (this.count > 5)
                    this.hour = 19;
            }
            else if (date.indexOf(start) > -1) {
                alert("데이터가 없습니다.");
                if (this.count > 5)
                    this.hour = 5;
            }
            else {
                alert("설치일(" + date + ") 이전 데이터는 없습니다.\r\n시작일이 설치일로 변경됩니다.");
                $(IDS.RAWSTART).val(date);
                if ($(IDS.RAWEND).val() < $(IDS.RAWSTART).val())
                    $(IDS.RAWEND).val(date);

                if (this.count > 5)
                    this.hour = 5;
            }

            this.date = date;

            // this.hour = 5;
            if (this.count > 5) {
                this.hour = 5;
            }

            this.table.loading = false;

            this.hideModal(this);
            return;
        }

        // if (data === null) {
        //     // this.append(this.direction, true);
        //     this.table.loading = false;
        //     this.hideModal(this);
        //     console.log('null append');
        //     return;
        // }

        if (!data || typeof data !== 'object') { // 정상 데이터가 아닐 경우
            this.table.loading = false;
            // console.log("7");
            this.hideModal(this);
            return;
        }

        if (data.raws.length <= 0) { // 데이터가 없을 경우 
            if (this.direction === LOAD.NONE) { // refresh 일 경우
                // console.log("raw detail refresh no data");
                // this.table.clear();

                this.table.loading = false;
                // console.log("8");
                this.hideModal(this);
                alert("데이터가 없습니다.");
                return;
            }

            this.append(this.direction);
            return;
        }

        // 날짜의 월에 해당하는 테이블이 존재하지 않을때
        // direction 에 따라서 월을 이동
        // start 와 limit 를 넘어가지 않게 해야 함.
        // if (data[0].pwrnm === '-SQLERROR') {

        // }

        // let pos = null;
        // if (data.length < 20) {
        //     this.table.append(data);
        //     pos 
        // }
        // else {
        //     this.table.refresh(data);
        // }
        // this.ivtCount = this.table.refresh(data);
        this.count = this.table.refresh(data);
        this.process(data);
        // console.log("9");
        this.hideModal(this);
        this.table.loading = false;
    }

    // responseReport(data, xhr) {
    //     this.toggleReport(false);
    //     if (xhr.readyState == 4 && xhr.status == 200) {
    //         let disposition = xhr.getResponseHeader('Content-Disposition');
    //         let filename;
    //         if (disposition && disposition.indexOf('attachment') !== -1) {
    //             let filenameRegex = /filename[^;=\n]*=((['"]).*?\2|[^;\n]*)/;
    //             let matches = filenameRegex.exec(disposition);
    //             if (matches != null && matches[1]) filename = matches[1].replace(/['"]/g, '');
    //         }
    //         // let blob = new Blob([data]);
    //         let link = document.createElement('a');
    //         link.href = window.URL.createObjectURL(data);
    //         link.download = filename;
    //         link.click();
    //     }
    //     else {
    //         alert("보고서 다운로드에 실패 하였습니다.");
    //     }
    // }

    process(data) {
        // console.log("RawDetail - process");
        if (!data || typeof data !== 'object')
            return;

        if (data.raws.length <= 0)
            return;

        let datetime = data.raws[0].evtdatme;
        this.date = datetime.substr(0, 10);
        // this.hour = Number(datetime.substr(11, 2));
        if (this.count > 5) {
            this.hour = Number(datetime.substr(11, 2));
        }

        // append 가 아닐때 설정.
        if (this.direction === LOAD.NONE) {
            // this.limitDate = this.date;
            this.limitHour = this.hour;
        }

        this.table.scrollPos(this.direction);
    }

    release() {
        this.table.loading = false;
        // console.log("10");
        this.hideModal(this);
        //        this.toggleReport();
    }
}
