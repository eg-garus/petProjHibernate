document.addEventListener("DOMContentLoaded", function () {

    var input = document.getElementById("f-title");
    var box = document.getElementById("ac-box");
    if (!input || !box) {
        return;
    }

    var timer = null;

    input.addEventListener("input", function () {
        clearTimeout(timer);
        var term = input.value.trim();
        if (term === "") {
            box.style.display = "none";
            return;
        }
        timer = setTimeout(function () {
            request(term);
        }, 250);
    });

    function request(term) {
        var xhr = new XMLHttpRequest();
        var url = input.getAttribute("data-url") + "?term=" + encodeURIComponent(term);
        xhr.open("GET", url, true);
        xhr.onload = function () {
            if (xhr.status !== 200) {
                return;
            }
            show(JSON.parse(xhr.responseText));
        };
        xhr.send();
    }

    function show(items) {
        box.innerHTML = "";
        if (items.length === 0) {
            box.style.display = "none";
            return;
        }
        items.forEach(function (item) {
            var div = document.createElement("div");
            div.className = "ac-item";
            div.textContent = item.title + "  ·  " + formatTime(item.duration)
                + "  ·  " + item.albumTitle;
            div.addEventListener("mousedown", function (event) {
                event.preventDefault();
                fill(item);
                box.style.display = "none";
            });
            box.appendChild(div);
        });
        box.style.display = "block";
    }

    function fill(item) {
        input.value = item.title;
        var duration = document.getElementById("f-duration");
        var album = document.getElementById("f-album");
        if (duration) {
            duration.value = item.duration;
        }
        if (album) {
            album.value = item.albumId;
        }
    }

    function formatTime(seconds) {
        var m = Math.floor(seconds / 60);
        var s = seconds % 60;
        return m + ":" + (s < 10 ? "0" : "") + s;
    }

    document.addEventListener("click", function (event) {
        if (event.target !== input && !box.contains(event.target)) {
            box.style.display = "none";
        }
    });
});
