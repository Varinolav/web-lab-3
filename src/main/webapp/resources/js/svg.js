function drawPoint(x, y, r, result) {

    const svgCenterX = 250;
    const svgCenterY = 250;

    const coordinateX = svgCenterX + parseFloat(x) / parseFloat(r) * 100;
    const coordinateY = svgCenterY - parseFloat(y) / parseFloat(r) * 100;

    let circle = document.createElementNS("http://www.w3.org/2000/svg", "circle");
    circle.setAttribute("cx", coordinateX.toString());
    circle.setAttribute("cy", coordinateY.toString());
    circle.setAttribute("r", "3");
    let success = result ? "pointer__success" : "pointer__failure";
    circle.setAttribute("class", success);
    $("svg").append(circle);
}


function drawPoints(items) {
    console.log(items);
    items.forEach((item) => {
        drawPoint(item.x, item.y, item.r, item.hit)
    });
}