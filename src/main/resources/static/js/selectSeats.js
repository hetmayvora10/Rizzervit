document.addEventListener('DOMContentLoaded', () => {
    const seats = document.querySelectorAll('.seat');
    const selectedSeats = new Set();
    const proceedButton = document.getElementById('proceed-button');

    seats.forEach(seat => {
        seat.addEventListener('click', () => {
            if (!seat.classList.contains('sold')) {
                seat.classList.toggle('selected');
                const seatNumber = seat.parentElement.querySelector('.row-label').textContent + seat.textContent;
                if (seat.classList.contains('selected')) {
                    selectedSeats.add(seatNumber);
                } else {
                    selectedSeats.delete(seatNumber);
                }
                updateButton();
            }
        });
    });

    function updateButton() {
        proceedButton.textContent = `Pay $ ${(selectedSeats.size * 24.99).toFixed(2)}`;
    }

    proceedButton.addEventListener('click', () => {
        const seatList = Array.from(selectedSeats).join(', ');
        const referrer = document.referrer;
    
        if (referrer && referrer.startsWith(window.location.origin)) {
            const url = new URL(referrer);
            url.searchParams.set('seats', seatList); // Add selected seats to query parameters
            window.location.href = url.href; // Redirect back to the referrer with updated parameters
        } else {
            alert('Error: Unable to navigate back to the previous page.');
        }
    });
});
