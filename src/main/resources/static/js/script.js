const shortenBtn = document.getElementById('shortenBtn');
const copyBtn = document.getElementById('copyBtn');
const originalUrlInput = document.getElementById('originalUrl');
const shortUrlInput = document.getElementById('shortUrl');
const resultDiv = document.getElementById('result');
const errorDiv = document.getElementById('error');
const clickCountP = document.getElementById('clickCount');

shortenBtn.addEventListener('click', async () => {
    const url = originalUrlInput.value;
    if (!url) return;

    shortenBtn.textContent = 'Acortando...';
    shortenBtn.disabled = true;
    errorDiv.classList.add('hidden');
    resultDiv.classList.add('hidden');

    try {
        const response = await fetch('/api/shorten', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ url }),
        });

        if (!response.ok) throw new Error('Failed to shorten');

        const data = await response.json();

        shortUrlInput.value = data.shortUrl;
        clickCountP.textContent = `Clicks registrados: ${data.clickCount}`;
        resultDiv.classList.remove('hidden');
    } catch (err) {
        errorDiv.classList.remove('hidden');
        console.error(err);
    } finally {
        shortenBtn.textContent = 'Acortar';
        shortenBtn.disabled = false;
    }
});

copyBtn.addEventListener('click', () => {
    shortUrlInput.select();
    document.execCommand('copy');

    const originalText = copyBtn.textContent;
    copyBtn.textContent = '¡Copiado!';
    copyBtn.style.background = '#10b981';

    setTimeout(() => {
        copyBtn.textContent = originalText;
        copyBtn.style.background = '';
    }, 2000);
});
