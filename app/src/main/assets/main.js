
const label = document.getElementById('value');
const btn = document.getElementById('execute');

if (!label) {
    throw new Error('Missing label');
}

if (!btn) {
    throw new Error('Missing btn');
}

if (!window.Worker) {
    throw new Error('Workers not available');
}

const worker = new Worker('worker.js');

btn.onclick = () => {
    worker.addEventListener('message', (value) => {
        label.innerText = value.data;
    }, {
        once: true,
    });

    worker.postMessage('req-number');
};