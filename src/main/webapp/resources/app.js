(function () {
    document.addEventListener('click', function (e) {
        const svg = e.target.closest('#plot');
        if (!svg) return;

        const rInput = document.getElementById('r_input'); // primefaces spinner input
        const rStr = (rInput?.value || '').trim();
        const r = Number(rStr.replace(',', '.'));
        if (!isFinite(r) || r <= 0) {
            alert('Сначала выберите R');
            return;
        }

        const rect = svg.getBoundingClientRect();
        const px = e.clientX - rect.left;
        const py = e.clientY - rect.top;

        const CENTER = 150;
        const SCALE  = 110;

        const x = ((px - CENTER) / SCALE) * r;
        const y = ((CENTER - py) / SCALE) * r;

        // только ограничиваем диапазон, не округляем
        const xClamped = Math.max(-4, Math.min(4, x));
        const yClamped = Math.max(-5, Math.min(3, y));

        // hidden поля
        document.getElementById('graph_x').value = trim(xClamped);
        document.getElementById('graph_y').value = trim(yClamped);

        // отправка
        document.getElementById('graphSubmit').click();
    });

    function trim(n) {
        return n.toFixed(5).replace(/0+$/,'').replace(/\.$/,'');
    }
})();
