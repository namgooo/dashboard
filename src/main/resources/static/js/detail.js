$(document).ready(function () {
    "use strict";
    $("#scroll-vertical-datatable").DataTable({
        scrollY: "560px",
//        scroller : true,
        scrollCollapse: !0,
        paging: !1,
//        padding : 0,
        authWidth : false,
//        info : false,
//        whiteSpace : 'nowrap',
//        textOverflow : 'ellipsis',
        overflow : 'hidden',
//        aaSorting : [],
        ordering : false,
        order : [[13, 'desc']],
        language: {
            paginate: {
                previous: "<i class='mdi mdi-chevron-left'>",
                next: "<i class='mdi mdi-chevron-right'>"
            }
        },
//        layout : {
//            tableLayout : fixed
//        },
        preDrawCallback : function() {
//            pageScrollPos = $('.dataTables_scrollBody').scrollTop();
        },
        drawCallback: function () {
            $(".dataTables_paginate > .pagination").addClass("pagination-rounded");
//            $('.dataTables_scrollBody').scrollTop(pageScrollPos);
        },
//        columns : [
//            { width : "11%" },
//            { width : "3%" },
//            { width : "20%" },
//            { width : "20%" },
//            { width : "3%" },
//            { width : "5%" },
//            { width : "5%" },
//            { width : "3%" },
//            { width : "4%" },
//            { width : "5%" },
//            { width : "5%" },
//            { width : "3%" },
//            { width : "3%" },
//            { width : "10%" },
//        ]
    }),
    $(".dataTables_length select").addClass("form-select form-select-sm"),
    $(".dataTables_length label").addClass("form-label")
});

//var dt = $("#scroll-vertical-datatable").DataTable({
//     scrollY: "560px",
//     scrollCollapse: !0,
//     paging: !1,
////        fontWeight : 100,
//     language: {
//         paginate: {
//             previous: "<i class='mdi mdi-chevron-left'>",
//             next: "<i class='mdi mdi-chevron-right'>"
//         }
//     },
//     drawCallback: function () {
//         $(".dataTables_paginate > .pagination").addClass("pagination-rounded")
//     }
//}),
//$(".dataTables_length select").addClass("form-select form-select-sm"),
//$(".dataTables_length label").addClass("form-label")


// [ 그래프 공통 함수 ]
// Date Control 날짜 설정(설정한 날짜 문자열로 반환)
function procDate(nBtnSel, startId, endId, today) {

    var now = new Date(today);
    var strStart, strEnd;
    switch (nBtnSel) {
        case 0 : // 사용자 선택
            var startDate = new Date($("#" + startId).val());
            var endDate = new Date($("#" + endId).val());

            if (startDate > endDate) {
                alert("시작일이 종료일보다 클 수 없으므로 종료일로 설정합니다.");
                startDate = endDate;
            }

            if (now < startDate || now < endDate) {
                alert("시작일이나 종료일이 오늘 날짜보다 클 수 없으므로 오늘 날짜로 설정합니다.");
                startDate = endDate = now;
            }

            const diffDate = (endDate.getTime() - startDate.getTime()) / (24 * 60 * 60 * 1000);
            if (diffDate <= 0)          nBtnSel = 1;
            else if (diffDate < 7)      nBtnSel = 2;
            else if (diffDate < 180)    nBtnSel = 3;
            else                        nBtnSel = 4;

            strStart = startDate.toISOString().slice(0, 10);
            strEnd = endDate.toISOString().slice(0, 10);
            break;
        case 1 :
        case 2 :
        case 3 :
        case 4 :
            if (nBtnSel == 1) {
                strStart = now.toISOString().slice(0, 10);
            }
            else if (nBtnSel == 2) {
                var week = new Date(today);
                week.setDate(now.getDate() - 6);
                strStart = week.toISOString().slice(0, 10);
            }
            else if (nBtnSel == 3) {
                strStart = now.toISOString().slice(0, 8) + '01';
            }
            else if (nBtnSel == 4) {
                strStart = now.toISOString().slice(0, 5) + '01-01';
            }

            strEnd = now.toISOString().slice(0, 10);
            break;
        default :
            alert("선택할 수 없는 기능입니다.");
            break;
    }

    $("#" + startId).val(strStart);
    $("#" + endId).val(strEnd);

    console.log("TODAY : " + today);
    console.log("START STRING : " + strStart);
    console.log("END STRING : " + strEnd);
    return [strStart, strEnd, nBtnSel];
}

// 비동기 통신 - 데이터 요청 및 반환
function procAsyncData(url, param, func, funcParam, divId) {

    $.ajax({
        url : url,
        type : "GET",
        async : true,
        data : param
    })
    .done(function (data) {
        console.log("AJAX URL : ", url);
        console.log("AJAX PARAM : ", param);
        console.log("ASYNC DATA : ", data);
        if (func != null && funcParam != null && divId != null) {
            func(data, funcParam);
            if (data.indexOf("DOCTYPE") === -1)
                $("#" + divId).replaceWith(data);
        }
        else if (func != null && funcParam != null && divId == null) {
            func(data, funcParam);
        }
        else if (func != null && funcParam == null && divId != null) {
            if (data.indexOf("DOCTYPE") === -1)
                $("#" + divId).replaceWith(data);
            func(data);
        }
        else if (func != null && funcParam == null && divId == null) {
            func(data);
        }
        else if (func == null && funcParam == null && divId != null) {
            if (data.indexOf("DOCTYPE") === -1)
                $("#" + divId).replaceWith(data);
//            $("#scroll-vertical-datatable").DataTable().draw(false);
        }
//        else {
//            alert(data);
//        }
//        $("#scroll-vertical-datatable").DataTable().draw();
    })
    .fail(function (data) {
        console.log("procAsyncData Fail");
        if ( data.responseCode )
            console.log( data.responseCode );
        return;
    })
    ;
}

// [ 날씨정보(navbar) ]
function procWeadayhis(today) {
    console.log("procWeadayhis");
    var url = "/dashboard/weadayhis";
    var param = {"today" : today};
    procAsyncData(url, param, null, null, "weadayhis");
}

function procWeadayhis(today, func) {
    console.log("procWeadayhis");
    var url = "/dashboard/weadayhis";
    var param = {"today" : today};
    procAsyncData(url, param, func, null, "weadayhis");
}

// [ 발전 상세 데이터 ]
function procIvtRawDetail(nBtnSel, func, nFlag, today) {
    console.log("procIvtRawDetail");
    var result = procDate(nBtnSel, "startDate", "endDate", today);
    var startDate = result[0];
    var endDate = result[1];
    if (nBtnSel === 0) nBtnSel = result[2];

    var url = "/dashboard/detail/ivtrawdetail";
    var param = {"btnSel" : nBtnSel, "startDate" : startDate, "endDate" : endDate};
    procAsyncData(url, param,func, nFlag, null);
}

// [ 발전 상세 데이터 - 스크롤 데이터 추가 ]
function procIvtRawAppend(nBtnSel, func, nFlag, currentdate, currenthour) {
    console.log("procIvtRawAppend");
    console.log("DATE : ", currentdate, " / ", "HOUR : ", currenthour);
    var strDate = currentDate;
//    var strDate;
//    if (0 < currenthour && currenthour <= 4) {
//        var today = new Date(currentdate);
//        var prev = new Date(currentdate);
//        prev.setDate(today.getDate() - 1);
//        strDate = prev.toISOString().slice(0, 10);
//        currenthour = 21;
//    }
//    else {
//        var today = new Date(currentdate);
//        var prev = new Date(currentdate);
//        prev.setDate(today.getDate() - 1);
//        strDate = prev.toISOString().slice(0, 10);
//    }

    console.log("CURRENT DATE : ", strDate);
    console.log("CURRENT HOUR : ", currenthour);

    var url = "/dashboard/detail/ivtrawappend";
    var param = {"btnSel" : nBtnSel, "currentDate" : strDate, "currentHour" : currenthour, 'direction' : nFlag};
    procAsyncData(url, param, func, nFlag, null);
}

// [ 발전 상세 데이터 ]
function procIvtRawReport(nBtnSel, func, today) {
    console.log("procIvtRawReport");
    var result = procDate(nBtnSel, "startDate", "endDate", today);
    var startDate = result[0];
    var endDate = result[1];
    if (nBtnSel === 0) nBtnSel = result[2];

    var url = "/dashboard/detail/ivtrawreport";
    var param = {"startDate" : startDate, "endDate" : endDate};
    procAsyncData(url, param, func, null, null);
    // URL.createobjectUrl 검색해볼것. !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
}



//function procIvtRawDetail(nBtnSel, today) { // ctrl id 는 #을 붙여서 바로 쓸수 있게..
//    console.log("procIvtRawDetail");
//    var result = procDate(nBtnSel, "startDate", "endDate", today);
//    var startDate = result[0];
//    var endDate = result[1];
//    if (nBtnSel === 0) nBtnSel = result[2];
//    var url = "/dashboard/detail/ivtrawdetail";
//    var param = {"btnSel" : nBtnSel, "startDate" : startDate, "endDate" : endDate};
//    var func = setGenChart;
//    procAsyncData(url, param, setGenChart, nBtnSel, null);
//}
