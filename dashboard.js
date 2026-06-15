document.getElementById('voteForm').addEventListener('submit', function(event) {
    event.preventDefault();

    const selectedCandidate = document.querySelector('input[name="candidate"]:checked');
    const messageEl = document.getElementById('voteMessage');

    if (!selectedCandidate) {
        messageEl.innerText = 'Please select a candidate before casting your vote.';
        messageEl.className = 'error';
        return;
    }

    messageEl.innerText = `Thank you! Your vote for ${selectedCandidate.value} has been cast.`;
    messageEl.className = 'success';
    disableVoting();
});

function disableVoting() {
    const radios = document.querySelectorAll('input[name="candidate"]');
    radios.forEach(radio => {
        radio.disabled = true;
    });
    const castButton = document.querySelector('.cast-button');
    castButton.disabled = true;
    castButton.style.cursor = 'default';
}
