// 추후 생성 시에 파라미터를 받을 수 있는 함수로 변경.

// static createGradient(height, size, colors, axistype, label) { ... }

const gradient = {
    noData: {
        text: "No data is available",
        align: "center",
        verticalAlign: "middle"
    },
    chart: {
        height: 236,                                        // parameter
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
            offsetY: -15,
            hollow: {
                margin: 0,
                padding: 2,
                size: "75",                                 // parameter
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
                    fontWeight: "600"
                },
                value: {
                    formatter: function (a) {
                        return a + " " + "kW"   // series, outp, capacity 를 받아서 
                    },
                    color: "#5C79FF",
                    fontSize: "19px",
                    fontWeight: "800",
                    offsetY: 4,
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
            gradientToColors: ["#9b252d", "#24344e"],       // parameter
            inverseColors: !1,
            opacityFrom: 1,
            opacityTo: 1,
            stops: [0, 100]
        }
    },
    series: [0.00],
    stroke: {
        lineCap: "round"
    },
    xaxis: {
        type: "numeric"                                       // parameter
    },
    labels: ["현재출력"]                                     // parameter
};

function getGradientOption(height = 236, raidalSize = "70", funcLabel, colors = ["#9b252d", "#24344e"], type = "numeric", labelText = ["현재출력"]) {
    return {
        chart: {
            height: height,                                        // parameter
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
                    padding: 0,
                    size: raidalSize,                                 // parameter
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
                        fontWeight: "600"
                    },
                    value: {
                        formatter: function (a) {
                            return a + " " + "kW" // funcLabel(a)   // series, outp, capacity 를 받아서 
                        },
                        color: "#5C79FF",
                        fontSize: "19px",
                        fontWeight: "800",
                        offsetY: 4,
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
                gradientToColors: colors, //["#9b252d", "#24344e"],       // parameter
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
            type: type                                       // parameter
        },
        labels: labelText
    };
}

// static createVScrolltable(height, order) { ... } .. 사이즈 조절 등 추가 파라미터 필요 시 수정.
const maintable = {
    // columnDefs: [{ width: '20%', targets: 0 }],
    scrollY: "186px",
    scrollCollapse: !0,
    fixedHeader: true,
    fixedColumns: true,
    scrollX: true,
    paging: !1,
    // authWidth : true,
    // overflow : 'hidden',
    order: [[0, 'asc'], [1, 'asc']],
    //    ordering : false,                 // thead arrow
    //    formSelect : disabled,
    language: {
        paginate: {
            previous: "<i class='mdi mdi-chevron-left'>",
            next: "<i class='mdi mdi-chevron-right'>"
        }
    },
    drawCallback: function () {
        $(".dataTables_paginate > .pagination").addClass("pagination-rounded")
    }
};

const detailtable = {
    // columnDefs: [{ width: '20%', targets: 0 }],
    scrollY: 'calc(100vh - 400px)',
    //    scrollY: "62vh",
    scrollCollapse: !0,
    fixedHeader: true,
    fixedColumns: true,
    scrollX: true,
    paging: !1,
    // authWidth : true,
    // overflow : 'hidden',
    //        aaSorting : [],
    ordering: false,
    order: [[13, 'desc']],
    language: {
        paginate: {
            previous: "<i class='mdi mdi-chevron-left'>",
            next: "<i class='mdi mdi-chevron-right'>"
        }
    },
    drawCallback: function () {
        $(".dataTables_paginate > .pagination").addClass("pagination-rounded");
    },
};
// ----- 생성 시에 이 부분 추가해서 생성해야 됨.
// $(".dataTables_length select").addClass("form-select form-select-sm")
// $(".dataTables_length label").addClass("form-label")

// static createMixed(height, labelLine, labelBar, colors, datacolors, axistype, funcLabel, funcTooltip) { ... }
// func... 은 한번 설정해놓으면 별도의 updateOptions 을 하지 않아도 될듯.. 테스트 해볼 것.!!!!!!!!!!!!!!!!!!!!!!!!!!!!
const mixed = {
    noData: {
        text: "No data is available",
        align: "center",
        verticalAlign: "middle"
    },
    chart: {
        // height: 280,                                    // parameter
        height: 385,
        type: "line",
        toolbar: {
            show: !1
        }
    },
    series: [
        {
            name: '발전량(Bar)',                        // parameter
            type: 'column',
            data: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
        },
        {
            name: '발전량(Line)',                       // parameter
            type: 'line',
            data: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
        }
    ],
    stroke: {
        width: [0, 4]
    },
    labels: ["05:00", "06:00", "07:00", "08:00", "09:00", "10:00", "11:00", "12:00",
        "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00"],                                       // { labels : Object.keys(series) };
    xaxis: {
        type: "string",
        // categories: [""],                   // update category
        tooltip: {
            enabled: !1
        },
        // axisBorder: {
        //     show: !1
        // },
        labels: {
            offsetY: 6,
            rotate: 0,
            rotateAlways: false,
            hideOverlappingLabels: true,
            showDuplicates: true,
            trim: false
        }

    },
    colors: mixedColors = ["#326ef0", "#ff0000"], // mixedDataColors ? mixedDataColors.split(",") : mixedColors,
    yaxis:
    {
        title: {
            text: ""
        },
        labels: {
            formatter: function (e) {                   // parameter
                if (e >= 1000)
                    return e.toFixed(1).toLocaleString();
                else
                    return e.toFixed(1);
            },
            offsetX: -15
        }
    },
    tooltip: {
        shared: true,
        intersect: false,
        followCursor: true,
        y: {
            formatter: function (y) {                   // parameter
                if (typeof y !== "undefined") {
                    return y.toFixed(2).toLocaleString() + " kWh";
                    // return  y.toFixed(2).toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",") + " kWh";
                }
                return y;
            }
        }
    },
    legend: {
        offsetY: 0,
        position: "top"
    },
    grid: {
        strokeDashArray: 7,
        borderColor: "#f1f3fa",
        padding: {
            bottom: 5
        }
    }
};


const lineColors = ["#FF00FF", "#FF9900", "#22FF00", "#0099FF", "#9900FF",
    "#FF00DD", "#FFBB00", "#00FF55", "#0077FF", "#BB00FF",
    "#FF00AA", "#FFDD00", "#00FF88", "#0055FF", "#DD00FF",
    "#FF0077", "#FBFF00", "#00FFCC", "#0033FF", "#D9D9D9",
    "#FF0044", "#DDFF00", "#00FFEE", "#0011FF", "#B5B5B5",
    "#FF0000", "#AAFF00", "#00EEFF", "#3300FF", "#919191",
    "#FF4000", "#77FF00", "#00CCFF", "#5500FF", "#696969",
    "#FF7700", "#44FF00", "#00AAFF", "#7700FF", "#383838"];

// static createMultiLine(height, axistype, funcLabel, funcTooltip) { ... }
const multiLine = { // options
    noData: {
        text: "No data is available",
        align: "center",
        verticalAlign: "middle"
    },
    chart: {
        height: 385,
        type: "line",
        toolbar: {
            show: !1
        }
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
    ],
    colors: lineColors, // = revenueDataColors ? revenueDataColors.split(",") : revenueColors,
    zoom: {
        enabled: !1
    },
    legend: {
        position: 'top',
        horizontalAlign: 'center',
        showForSingleSeries: true,
        floating: false,
        fontSize: '12px',
        height: 40,
        offsetX: 0,
        offsetY: 0,
        onItemHover: {
            highlightDataSeries: true
        },
        onItemClick: {
            toggleDataSeries: true
        },
        itemMargin: {
            horizontal: 0,
            vertical: 0
        },
        markers: {
            width: 10,
            height: 10,
            radius: 10,
            offsetX: 2,
            offsetY: 1
        },
        // position : "top"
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
        categories: [""],                   // update category
        tooltip: {
            enabled: !1
        },
        axisBorder: {
            show: !1
        },
        labels: {
            offsetY: 6,
            rotate: 0,
            rotateAlways: false,
            hideOverlappingLabels: true,
            showDuplicates: true,
            trim: false
        }
    },
    grid: {
        strokeDashArray: 7
    },
    yaxis: {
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
        style: {
            fontSize: "12px",
            fontWeight: 1,
            padding: 0,
            margin: 0,
            bodySpacing: 0,
            boxPadding: 0,
        },
        y: {
            padding: 0,
            group: {
                padding: 0,
            },
            formatter: function (y) {
                if (typeof y !== "undefined") {
                    return y.toFixed(2) + " kWh";
                }
                return y;
            }
        },
    }
};