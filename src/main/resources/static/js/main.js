class GradientChart {
    id;
    series = 1; // percent
    values = 2; // display value - dataLabels
    colors;
    datacolors;
    option;
    chart;
    // 실시간으로 변경되어야 될 값(변경할 수 있는 함수 필요)
    // - percent 로 들어갈 값
    // - 실제 표시될 값

    // 한번 들어가면 고정으로 계속 유지될 값
    // - 실제 표시될 값의 단위
    // - xaxis - type
    // - labels - 표시될 값의 설명

    // new ApexCharts 에 대해서 알아보기. 클래스가 있을듯함.

    constructor(id, label, measure, height = 236, axistype = 'numeric', colors = ["#8f75da", "#727cf5"]) {
        this.id = id;
        this.colors = colors;
        this.datacolors = $("#" + id).data("colors");
        this.option = {
            chart: {
                height: height,
                type: "radialBar",
                toolbar: {
                    show: !1
                }
            },
            plotOptions: {
                radialBar: {
                    startAngle: -150,
                    endAngle: 150,
                    offsetX: 0,
                    offsetY: -6,
                    hollow: {
                        margin: 0,
                        padding : 0,
                        size: "70",
                        background: "transparent",
                        image: void 0,
                        imageOffsetX: 0,
                        imageOffsetY: 0,
                        position: "front",
                        dropShadow: {
                            enabled: !0,
                            top: 3,
                            left: 0,
                            blur: 4,
                            opacity: .24
                        }
                    },
                    track: {
                        background: "rgba(170,184,197, 0.2)",
                        strokeWidth: "80%",
                        margin: 0
                    },
                    dataLabels: {
                        showOn: "always",
                        name: {
                            offsetY: -10,
                            show: !0,
                            color: "#5C79FF",
                            fontSize: "18px",
                            fontWeight : "600"
                        },
                        value: {
                            formatter: function (a) {
                                return a + " " + measure
                            },
                            color: "#5C79FF",
                            fontSize: "19px",
                            fontWeight : "800",
                            offsetY : 4,
                            show: !0
                        }
                    }
                }
            },
            fill: {
                type: "gradient",
                gradient: {
                    shade: "dark",
                    type: "horizontal",
                    shadeIntensity: .5,
                    gradientToColors: this.colors = this.datacolors ? this.datacolors.split(",") : this.colors,
                    inverseColors: !1,
                    opacityFrom: 1,
                    opacityTo: 1,
                    stops: [0, 100]
                }
            },
            series: [this.series],
            stroke: {
                lineCap: "round"
            },
            xaxis: {
              type: axistype
            },
            labels: [label]
        };

        this.chart = new ApexCharts(document.querySelector("#" + id), this.option);
    }

    set series(value) {
        this.series = value;
        // updateSeries 필요시 작성
    }

    set labels(value) {
        this.labels = value;
        // updateOptions 필요시 작성.. 해당 부분만 update 하면 어떻게 될지..?
    }

    render() {
        if (this.chart)
            this.chart.render();
    }

    update(series, labels) {
        this.series(series);
        this.labels(labels);
        this.render();
    }
}















// [ 인버터별 발전현황 ]
$(document).ready(function() {
    "use strict";
    $("#scroll-vertical-datatable").DataTable({
        scrollY: "186px",
        scrollCollapse: !0,
        paging: !1,
        authWidth : false,
        overflow : 'hidden',
        order : [[0, 'asc'], [1, 'asc']],
//        ordering : false,
//        formSelect : disabled,
        language: {
            paginate: {
                previous: "<i class='mdi mdi-chevron-left'>",
                next: "<i class='mdi mdi-chevron-right'>"
            }
        },
        drawCallback: function () {
            $(".dataTables_paginate > .pagination").addClass("pagination-rounded")
        }
    }),
    $(".dataTables_length select").addClass("form-select form-select-sm")
    $(".dataTables_length label").addClass("form-label")
});

//document.write("<script src='module.js'></script>");
//console.log("PATH : ");
//console.log(window.location.pathname);
//import * as temp from '../../../js/module.js';


//gradientChart = new GradientChart("gradient-chart", "현재출력", "kW");
//gradientChart.render();

// [ 발전현황 - OUTP ]
var gradientColors = ["#8f75da", "#727cf5"], gradientDataColors = $("#gradient-chart").data("colors"), gradientOptions = {
    chart: {
        height: 236,
        type: "radialBar",
        toolbar: {
            show: !1
        }
    },
    plotOptions: {
        radialBar: {
            startAngle: -150,
            endAngle: 150,
            offsetX: 0,
            offsetY: -6,
            hollow: {
                margin: 0,
                padding : 0,
                size: "70",
                background: "transparent",
                image: void 0,
                imageOffsetX: 0,
                imageOffsetY: 0,
                position: "front",
                dropShadow: {
                    enabled: !0,
                    top: 3,
                    left: 0,
                    blur: 4,
                    opacity: .24
                }
            },
            track: {
                background: "rgba(170,184,197, 0.2)",
                strokeWidth: "80%",
                margin: 0
            },
            dataLabels: {
                showOn: "always",
                name: {
                    offsetY: -10,
                    show: !0,
                    color: "#5C79FF",
                    fontSize: "18px",
                    fontWeight : "600"
                },
                value: {
                    formatter: function (a) {
                        return a + " kW"
                    },
                    color: "#5C79FF",
                    fontSize: "19px",
                    fontWeight : "800",
                    offsetY : 4,
                    show: !0
                }
            }
        }
    },
    fill: {
        type: "gradient",
        gradient: {
            shade: "dark",
            type: "horizontal",
            shadeIntensity: .5,
            gradientToColors: gradientColors = gradientDataColors ? gradientDataColors.split(",") : gradientColors,
            inverseColors: !1,
            opacityFrom: 1,
            opacityTo: 1,
            stops: [0, 100]
        }
    },
    series: [0],
    stroke: {
        lineCap: "round"
    },
    xaxis: {
      type: 'numeric'
    },
    labels: ["현재출력"]
};
(gradientChart = new ApexCharts(document.querySelector("#gradient-chart"), gradientOptions)).render();



// [ 발전현황 그래프 ]
var mixedColors = ["#727cf5", "#0acf97"], mixedDataColors = $("#line-column-mixed").data("colors"), mixedOptions = {
    chart: {
        height: 280,
        type: "line",
        toolbar: {
            show: !1
        }
    },
    series: [{
            name: "발전량(Bar)",
            type: "column",
            data: [0]
        }, {
            name: "발전량(Line)",
            type: "line",
            data: [0]
        }
    ],
    stroke: {
        width: [0, 4]
    },
    labels: [""],
    xaxis: {
        type: "string"
    },
    colors: mixedColors = mixedDataColors ? mixedDataColors.split(",") : mixedColors,
    yaxis: {
        title: {
            text: ""
        },
        labels: {
            formatter: function (e) {
                if (e >= 1000)
                    return e.toFixed(1).toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
                else
                    return e.toFixed(1);
            },
            offsetX: -15
        }
    },
    tooltip: {
        shared: true,
        intersect: false,
        y: {
            formatter: function (y) {
                if(typeof y !== "undefined") {
                    return  y.toFixed(2).toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",") + " kWh";
                }
                return y;
            }
        }
    },
//    dataLabels : {
//        formatter: function (y) {
//            if(typeof y !== "undefined") {
//                if (e >= 1000)
//                    return y.toFixed(2).toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",") + " kWh";
//                else
//                    return y.toFixed(2) + " kWh";
////                    return  y.toFixed(2) + " kWh";
//            }
//            return y;
//        }
//    },
    legend: {
        offsetY: 0
    },
    grid: {
        borderColor: "#f1f3fa",
        padding: {
            bottom: 5
        }
    }
};
(mixedChart = new ApexCharts(document.querySelector("#line-column-mixed"), mixedOptions)).render();



// [ 인버터별 발전현황 그래프 ]
var revenueColors = ["#FF00FF", "#FF9900", "#22FF00", "#0099FF", "#9900FF",
                     "#FF00DD", "#FFBB00", "#00FF55", "#0077FF", "#BB00FF",
                     "#FF00AA", "#FFDD00", "#00FF88", "#0055FF", "#DD00FF",
                     "#FF0077", "#FBFF00", "#00FFCC", "#0033FF", "#D9D9D9",
                     "#FF0044", "#DDFF00", "#00FFEE", "#0011FF", "#B5B5B5",
                     "#FF0000", "#AAFF00", "#00EEFF", "#3300FF", "#919191",
                     "#FF4000", "#77FF00", "#00CCFF", "#5500FF", "#696969",
                     "#FF7700", "#44FF00", "#00AAFF", "#7700FF", "#383838"];
//var revenueColors = ["#FF00FF", "#FF00DD", "#FF00AA", "#FF0077", "#FF0044",
//                     "#FF0000", "#FF4000", "#FF7700", "#FF9900", "#FFBB00",
//                     "#FFDD00", "#FBFF00", "#DDFF00", "#AAFF00", "#77FF00",
//                     "#44FF00", "#22FF00", "#00FF55", "#00FF88", "#00FFCC",
//                     "#00FFEE", "#00EEFF", "#00CCFF", "#00AAFF", "#0099FF",
//                     "#0077FF", "#0055FF", "#0033FF", "#0011FF", "#3300FF",
//                     "#5500FF", "#7700FF", "#9900FF", "#BB00FF", "#DD00FF",
//                     "#D9D9D9", "#B5B5B5", "#919191", "#696969", "#383838"];
//var revenueColors = ["#727cf5", "#0acf97", "#fa5c7c", "#ffbc00"]; // #37404A, #FAFAFC, #EBEEF0
var revenueDataColors = $("#revenue-chart").data("colors"), revenueOptions = { // options
    chart: {
        height: 280,
        type: "line",
        toolbar: {
            show: !1
        }
//        dropShadow: {
//            enabled: !0,
//            opacity: .2,
//            blur: 7,
//            left: -7,
//            top: 7
//        }
    },
    dataLabels: {
        enabled: !1
    },
    stroke: {
        curve: "smooth",
        width: 2
    },
    series: [
        {
            name: "",
            data: [0]
        },
//        {
//            name: "INV 2",
//            data: [0, 15, 10, 30, 15, 35, 25]
//        },
//        {
//            name: "INV 3",
//            data: [5, 10, 15, 35, 10, 40, 0]
//        }
    ],
    colors: revenueColors, // = revenueDataColors ? revenueDataColors.split(",") : revenueColors,
    zoom: {
        enabled: !1
    },
    legend: {
        position : 'bottom',
        horizontalAlign : 'center',
        showForSingleSeries : true,
        floating : false,
        fontSize : '12px',
        height : 40,
        offsetX : 0,
        offsetY : 10,
        onItemHover : {
            highlightDataSeries : true
        },
        itemMargin : {
            horizontal : 0,
            vertical : 0
        },
        markers : {
            width : 10,
            height : 10,
            radius : 10,
            offsetX : 2,
            offsetY : 1
        }
//        position : "bottom",
//        style : {
//            fontSize : "10px",
//            fontWeight : 50,
//            margin : 0,
//            padding : 0
//        }
    },
    xaxis: {
        type: "string",
        categories: [""],
        tooltip: {
            enabled: !1
        },
        axisBorder: {
            show: !1
        }
    },
    grid: {
        strokeDashArray: 7
    },
    yaxis: {
//        tooltip : {
//            enabled : true,
//            padding : 0,
//            margin : 0,
//        },
        labels: {
            formatter: function (e) {
                return e.toFixed(2)
            },
            offsetX: -15
        }
    },
    tooltip: {
        shared: true,
        intersect: false,
//        padding : 0,
//        margin : 0,
//        bodySpacing : 0,
//        boxPadding : 0,
        style : {
            fontSize : "12px",
            fontWeight : 1,
            padding : 0,
            margin : 0,
            bodySpacing : 0,
            boxPadding : 0,
        },
        y: {
            padding : 0,
            group : {
                padding : 0,
            },
            formatter: function (y) {
                if(typeof y !== "undefined") {
                    return  y.toFixed(2) + " kWh";
                }
            return y;
            }
        },

//        arrowHeight : 0,
//        series : {
//            group : {
//                maxHeight : 1
//            }
//        },
//        items : {
//            display : "inline-flex",
//            padding : 0,
//            margin : 0,
//            bodySpacing : 0,
//            boxPadding : 0,
//        },
//        y : {
//            padding : 0,
//            margin : 0,
//            bodySpacing : 0,
//            boxPadding : 0,
//            title : {
//                padding : 0,
//                margin : 0,
//                bodySpacing : 0,
//                boxPadding : 0,
//                formatter : (seriesName) => "<span class='py-0 my-0'>" + seriesName + "</span>",
//            },
//            formatter: function(value, { series, seriesIndex, dataPointIndex, w }) {
//                      return "<span class='py-0 my-0'>" + value + "</span>"
//                      }
//
//        },

//        custom: function({series, seriesIndex, dataPointIndex, w}) {
//            console.log("SERIES :", series);
//            console.log("SERIES INDEX : ", seriesIndex);
//            console.log("DATA POINT INDEX : ", dataPointIndex);
//            console.log("W : ", w);
//            return series[seriesIndex][dataPointIndex];
//
////            return (
////                    '<div class="arrow_box">' +
////                    for (var data in series) {
////                        ""<span>" +"
////                    }
////                    "<span>" + "SERIES : "+ series +
////                    " SERIESINDEX : " + seriesIndex +
////                    " DATAPOINTINDEX : " + dataPointIndex +
////                    " W : " + w +
//////                    w.globals.labels[dataPointIndex] +
//////                    ": " +
//////                    series[seriesIndex][dataPointIndex] +
////                    "</span>" +
////                    "</div>"
////                );
//            },

//        onDatasetHover: {
//            highlightDataSeries: false,
//        },
//        items : {
//            display : "flex"
//        }
//        followCursor : true

//        markers : {
//            show : true
//        }
//        padding : 1,
//        bodySpacing : 1,
//        margin : 1,
//        style : {
//            fontSize : "10px",
//            fontWeight : 1,
//            margin : 1,
//            padding : 1,
//            bodySpacing : 1
//        }
    }
};
(revenueChart = new ApexCharts(document.querySelector("#revenue-chart"), revenueOptions)).render();


// [ 그래프 공통 함수 ]
// Date Control 날짜 설정(설정한 날짜 문자열로 반환)
function procDate(nBtnSel, startId, endId, today) {

    var now = new Date(today);
    var strStart, strEnd;
    switch (nBtnSel) {
        case 0 : // 사용자 선택
//            var start = $("#" + startId).val();
//            console.log("SEL START CTRL : " + start);
            var startDate = new Date($("#" + startId).val());
//            console.log("SEL START DATE : " + startDate);

//            var end = $("#" + endId).val();
//            console.log("SEL END CTRL : " + end);
            var endDate = new Date($("#" + endId).val());
//            console.log("SEL END DATE : " + endDate);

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
//                strEnd = now.toISOString().slice(0, 10);
//                startDate = now;
//                strStart = startDate.toISOString().slice(0, 10);
            }
            else if (nBtnSel == 2) {
                var week = new Date(today);
                week.setDate(now.getDate() - 6);
                strStart = week.toISOString().slice(0, 10);
//                strEnd = now.toISOString().slice(0, 10);
//                startDate = now;
//                startDate.setDate(now.getDate() - 6);
//                strStart = startDate.toISOString().slice(0, 10);
            }
            else if (nBtnSel == 3) {
                strStart = now.toISOString().slice(0, 8) + '01';
//                strEnd = now.toISOString().slice(0, 10);
//                strEnd = now.toISOString().slice(0, 8) + '31';
//                var endDate = new Date(now.getFullYear(), now.getMonth() + 1, 1);
//                endDate.setDate(-1);
//                strEnd = endDate.toISOString().slice(0, 10);

//                console.log("YEAR : " + now.getFullYear());
//                console.log("MONTH : " + now.getMonth());
//                startDate = new Date(now.getFullYear(), now.getMonth(), 1);
//                strStart = startDate.toISOString().slice(0, 10);
//                strStart += "01";
            }
            else if (nBtnSel == 4) {
                strStart = now.toISOString().slice(0, 5) + '01-01';
//                strEnd = now.toISOString().slice(0, 10);
//                strEnd = now.toISOString().slice(0, 5) + '12-31';
//                console.log("YEAR : " + now.getFullYear());
//                startDate = new Date(now.getFullYear(), 0, 1);
//                strStart = startDate.toISOString().slice(0, 10);
//                strStart += "01-01";
            }

            strEnd = now.toISOString().slice(0, 10);
            break;
        default :
//            strStart = startDate.toISOString().slice(0, 10);
//            strEnd = endDate.toISOString().slice(0, 10);
            alert("선택할 수 없는 기능입니다.");
            break;
    }

    // startDate 를 ISOString 으로 변환 시 2023-12-31 로 변경됨.. 이유가 뭘까..
//    if (startDate.getFullYear() == endDate.getFullYear() && startDate.getMonth() == endDate.getMonth() && startDate.getDate() == endDate.getDate()) {
//        strStart = strEnd = endDate.toISOString().slice(0, 10);
//    }
//    else {
//        strStart = startDate.toISOString().slice(0, 10);
//        strEnd = endDate.toISOString().slice(0, 10);
//    }

//    strStart = startDate.getFullYear() + '-' + _pad(startDate.getMonth()+1, 2) + '-' + _pad(startDate.getDate(), 2);
//    strEnd = endDate.getFullYear() + '-' + _pad(endDate.getMonth()+1, 2) + '-' + _pad(endDate.getDate(), 2);

    console.log("TODAY : " + today);
//    console.log("START DATE : " + startDate);
//    console.log("END DATE : " + endDate);
    console.log("START STRING : " + strStart);
    console.log("END STRING : " + strEnd);

    $("#" + startId).val(strStart);
    $("#" + endId).val(strEnd);

    console.log("END STRING 2 : " + strEnd);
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
        // SESSION 풀린 경우 각 함수에서 처리 필요.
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
        }
    })
    .fail(function (data) {
        console.log("procAsyncData Fail : ", data);
        if ( data.responseCode )
            console.log('procAsyncData ajax fail code : ', data.responseCode );
        return ;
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

//// [ 발전현황 - outp 설정 ]
//function setGenStatus(genStatusDto) {
//    console.log("setGenStatus");
//    // GenStatus - 추가로 설정해야 될 항목이 있을 경우 여기에 추가.
//    setGenStatusOutp(genStatusDto.genOutputDto.outp, genStatusDto.genPowerDto.capacity);
//}

// ------------------------- 비동기 오류 수정해야 함.
function setGenStatusOutp(outp, capacity) {
        console.log("setGenStatusOutp");
        console.log("genStatusDto : ", outp, capacity);
        var value = outp.toString();
        if (outp >= 1000) {
            value = value.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",")
            console.log("REPLACE OUTP : ", value);
        }

        // updateSeries - outp / capacity 의 값으로 넣기
        // updateOptions - nBtnSel 으로 단위를 확인해서 outp 를 가공해서 넣어줌, outp 를 그대로 출력.
        var outpValue = {
            plotOptions: {
                radialBar: {
                    dataLabels: {
                        value: {
                            formatter: function (e) {
//                                return "[ " + outp + " kW ]"
                                return value + " kW"
                            },
                        }
                    }
                }
            },
        }
        gradientChart.updateOptions(outpValue);
    //    var label = ['[ ' + outp + ' kW ]'];
    //    gradientChart.updateOptions({labels : label});
//        console.log("setGenStatusOutp2");
        var series = [outp > 0 ? outp / capacity * 100 : 0];
    //    var series = [outp];
        gradientChart.updateSeries(series);
//        console.log("setGenStatusOutp3");
}

// [ 발전현황 - GenStatus ]
function procGenStatus(today) {
    console.log("procGenStatus");
    var url = "/dashboard/main/genstatus";
    var param = {"today" : today};
    procAsyncData(url, param, null, null, "genstatus");
}

function procGenStatus(today, func) {
    console.log("procGenStatus");
    var url = "/dashboard/main/genstatus";
    var param = {"today" : today};
    procAsyncData(url, param, func, null, "genstatus");
}

// [ 발전현황 - GenPower ]
function procGenPower(today) {
    console.log("procGenPower");
    var url = "/dashboard/main/genpower";
    var param = {"today" : today};
    procAsyncData(url, param, null, null, "genpower");
}

// [ 발전현황 - GenPower ]
function procGenPower(today, func) {
    console.log("procGenPower");
    var url = "/dashboard/main/genpower";
    var param = {"today" : today};
    procAsyncData(url, param, func, null, "genpower");
}

function procGenOutput(today) {
    console.log("procGenOutput");
    var url = "/dashboard/main/genoutput";
    var param = {"today" : today};
    procAsyncData(url, param, setGenStatus, null, null);
}

// [ 인버터별 발전현황 ]
function procIvtGenStatus(today) {
    console.log("procIvtGenStatus");
    var url = "/dashboard/main/ivtgenstatus";
    var param = {"today" : today};
    procAsyncData(url, param, null, null, "ivtgenstatus");
}

// [ 인버터별 발전현황 ]
function procIvtGenStatus(today, func) {
    console.log("procIvtGenStatus");
    var url = "/dashboard/main/ivtgenstatus";
    var param = {"today" : today};
    procAsyncData(url, param, func, null, null);
}

// [ 발전현황 그래프 관련 함수 ]
// 발전현황 그래프 - Data 를 받아서 차트에 적용하는 함수
function setGenChart(genChartDto, nBtnSel) {
    if (!genChartDto || typeof genChartDto !== 'object')
        return ;

    console.log("setGenChart");
    // LIST 로 받았을때 처리
//    console.log("LIST AXIS : ", genChartDto.listAxis);
//    console.log("LIST SERIES : ", genChartDto.listSeries);
//
//    var label = {labels : genChartDto.listAxis};
//    var series = [{name : "Power(Bar)",  type: "column", data : genChartDto.listSeries},
//                  {name : "Power(Line)", type: "line",   data : genChartDto.listSeries}];

//    console.log("UNTID : ", genChartDto.untid);
//    console.log("AXIS : ", Object.keys(genChartDto.mapChart)); // genChartDto.mapChart.keys());
//    console.log("SERIES : ", Object.values(genChartDto.mapChart)); // .values());



    var label = { labels : Object.keys(genChartDto.mapChart) };
    mixedChart.updateOptions(label);
//    var series = [{name : "발전량(Bar)",  type: "column", data : Object.values(genChartDto.mapChart)},
//                  {name : "발전량(Line)", type: "line",   data : Object.values(genChartDto.mapChart)}];

    var tooltip = {
        tooltip : {
            y: {
                formatter: function (y) {
                    if(typeof y !== "undefined") {
                        if (y >= 1000)
                            return y.toFixed(2).toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",") + (nBtnSel === 4 ? " MWh" : " kWh");
                        else
                            return y.toFixed(2) + (nBtnSel === 4 ? " MWh" : " kWh");

//                        return y.toFixed(2) + (nBtnSel === 4 ? " MWh" : " kWh");
                    }
                    return y;
                }
            }
        },
    };
    mixedChart.updateOptions(tooltip);

    var series = [{data : Object.values(genChartDto.mapChart)},
                  {data : Object.values(genChartDto.mapChart)}];
    mixedChart.updateSeries(series);
}



// 발전현황 그래프 전체 처리
// - 추후 pwrid 가 파라미터가 될 수 있음.
function procGenChart(nBtnSel, today) { // ctrl id 는 #을 붙여서 바로 쓸수 있게..
    console.log("procGenChart");
    var result = procDate(nBtnSel, "startDateGen", "endDateGen", today);
    var startDate = result[0];
    var endDate = result[1];
    if (nBtnSel === 0) nBtnSel = result[2];
    var url = "/dashboard/main/genchart";
    var param = {"btnSelGen" : nBtnSel, "startDateGen" : startDate, "endDateGen" : endDate};
    var func = setGenChart;
    procAsyncData(url, param, setGenChart, nBtnSel, null);
}



// [ 인버터별 발전현황 그래프 관련 함수 ]
// 인버터별 발전현황 그래프 - Data 를 받아서 차트에 적용하는 함수
function setIvtGenChart(ivtGenChartDto, nBtnSel) {
    if (!ivtGenChartDto || typeof ivtGenChartDto !== 'object')
        return ;

    console.log("setIvtGenChart");
    var label = {
        xaxis: {
            categories : ivtGenChartDto.listAxis,
        }
    };
    console.log("REVENUE CHART LABEL : ", label);
    revenueChart.updateOptions(label);

    var tooltip = {
        tooltip: {
            y: {
                formatter: function (y) {
                    if(typeof y !== "undefined") {
                        return y.toFixed(2) + (nBtnSel === 4 ? " MWh" : " kWh");
                    }
                    return y;
                }
            }
        },
    };
    revenueChart.updateOptions(tooltip);

// DTO 멤버 데이터
//    // AXIS
//    private ArrayList<String> listAxis;
//    // KEY : IVTID / VALUE : PWRNM
//    private HashMap<String, String> mapIvtPwrnm = new HashMap<>();
//    // KEY : IVTID / VALUE - KEY : AXIS / VALUE : TPG
//    private SortedMap<String, SortedMap<String, Float>> mapIvtChart = new TreeMap<>();

    console.log(ivtGenChartDto.mapIvtPwrnm);
    var mapPwrnm = new Map();
    for (const [key, value] of Object.entries(ivtGenChartDto.mapIvtPwrnm)) {
        mapPwrnm.set(key, value);
    }
    console.log("MAP IVT PWRNM : ", mapPwrnm);
    var series = [];
    revenueChart.resetSeries();
    for (const [key, value] of Object.entries(ivtGenChartDto.mapIvtChart)) {
        var pwrnm = mapPwrnm.get(key);
        console.log("PWRNM : ", pwrnm);
        series.push({ name : pwrnm, data : Object.values(value) });
    }

    // console.log("REVENUE CHART SERIES : ", series);
    revenueChart.updateSeries(series);
}

// 인버터별 발전현황 그래프 전체 처리
function procIvtGenChart(nBtnSel, today) { // ctrl id 는 #을 붙여서 바로 쓸수 있게..
    console.log("procIvtGenChart");
    var result = procDate(nBtnSel, "startDateIvt", "endDateIvt", today);
    var startDate = result[0];
    var endDate = result[1];
    if (nBtnSel === 0) nBtnSel = result[2];
    console.log("START & END : ", startDate, endDate);
    var url = "/dashboard/main/ivtgenchart";
    var param = {"btnSelGen" : nBtnSel, "startDateGen" : startDate, "endDateGen" : endDate};
    var param = {"btnSelIvt" : nBtnSel, "startDateIvt" : startDate, "endDateIvt" : endDate};
    procAsyncData(url, param, setIvtGenChart, nBtnSel, null);
}
