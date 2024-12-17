let img1 = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQDb8O2d1i1OJ7FIzZFTJTOVylcC8x5XT4iBQ&s";
let img24 = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSEnzWRkeRjv7fTFRWTFnFj3WrUakycnYxhAg&s"
let img57 = "https://t4.ftcdn.net/jpg/05/29/85/11/360_F_529851178_wgU3Oy3LnqLPgHNxICdc8wThDjW3ZlEY.jpg";
let img810 = "https://img.freepik.com/free-vector/hand-drawn-transport-truck_23-2149166401.jpg"

window.onload = function() {
    selectSeat(1);
} // set the default seat selection to 1

// Function to handle seat selection
function selectSeat(seatNumber) {
    // Remove active class from all buttons
    let buttons = document.querySelectorAll('.seat-btn');
    buttons.forEach(button => button.classList.remove('active'));

    // Add active class to the selected button
    buttons[seatNumber - 1].classList.add('active');
    const image = document.getElementById('img');
    if (seatNumber == 1 ) {
        image.src = img1;
    } else if (seatNumber >= 2 && seatNumber <= 4) {
        image.src = img24;
    } else if (seatNumber >= 5 && seatNumber <= 7) {
        image.src = img57;
    } else if (seatNumber >= 8 && seatNumber <= 10) {
        image.src = img810;
    }
}

// Function to confirm seat selection
/*function confirmSeats() {
    let selectedSeat = document.querySelector('.seat-btn.active');
    if (selectedSeat) {
        alert(`You selected ${selectedSeat.textContent} seat(s).`);
    } else {
        alert('Please select the number of seats.');
    }
}*/

document.addEventListener('DOMContentLoaded', () => {
    let selectedNumberOfSeats = 0; // Initialize the selected number of seats

    // Function to set the selected number of seats
    function selectSeat(numberOfSeats) {
        selectedNumberOfSeats = numberOfSeats; // Store the selected number of seats
    }

    // Example usage: Set the selected number of seats to 3
    // This should be replaced with actual logic to get the selected number of seats
    selectSeat(3);

    const selectSeatsButton = document.querySelector('.select-seat-btn'); // Select the "Select Seats" button

    if (!selectSeatsButton) {
        console.error('Select Seats button not found.');
        return;
    }

    selectSeatsButton.addEventListener('click', () => {
        if (!selectedNumberOfSeats) {
            alert('Please select the number of tickets first.'); // Validate that a ticket number is selected
            return;
        }

        const referrer = document.referrer; // Get the referrer URL

        if (referrer && referrer.startsWith(window.location.origin)) {
            const url = new URL(referrer);
            url.searchParams.set('quantity', selectedNumberOfSeats); // Add selected number of tickets as a query parameter
            window.location.href = url.href; // Redirect back to the referring page with updated parameters
        } else {
            alert('Error: Unable to navigate back to the previous page.');
        }
    });

    // Example function to handle seat selection
    const seatButtons = document.querySelectorAll('.seat-btn');
    seatButtons.forEach(button => {
        button.addEventListener('click', () => {
            seatButtons.forEach(btn => btn.classList.remove('active'));
            button.classList.add('active');
            const numberOfSeats = parseInt(button.textContent, 10);
            selectSeat(numberOfSeats);
        });
    });
});