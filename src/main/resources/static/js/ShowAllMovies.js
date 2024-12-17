document.addEventListener('DOMContentLoaded', function () {
    const movies = document.querySelectorAll('.movie-item');


    movies.forEach(movie => {
        movie.addEventListener('dblclick', function () {
            const movieItem = movie.closest('.movie-item'); // used to traverse up the DOM tree from the target element until an element that matches the selector passed is found


            // getting all the attributes of the movie using getAttribute method
            const movieName = movie.getAttribute('data-name');
            const movieGenre = movie.getAttribute('data-genre');
            const movieTime = movie.getAttribute('data-time');
            const movieRating = movie.getAttribute('data-rating');
            const movieDate = movie.getAttribute('data-date');
            const movieDirector = movie.getAttribute('data-director');
            const movieActors = movie.getAttribute('data-actors');
            const movieLang = movie.getAttribute('data-lang');
            const movieDescription = movie.getAttribute('data-description');
            const moviePoster = movie.querySelector('.movie-poster').src; // gets the src of the movie poster using the querySelector method

            const newWindow = window.open("/MovieDetails.html", "_blank"); // open a new tab to further show all the details of the movie

            newWindow.onload = function () {
                newWindow.document.getElementById('movie-poster').src = moviePoster;
                newWindow.document.getElementById('movie-name').textContent = movieName;
                newWindow.document.getElementById('movie-genre').textContent = movieGenre;
                newWindow.document.getElementById('movie-time').textContent = movieTime;
                newWindow.document.getElementById('movie-rating').textContent = movieRating;
                newWindow.document.getElementById('movie-director').textContent = movieDirector;
                newWindow.document.getElementById('movie-actors').textContent = movieActors;
                newWindow.document.getElementById('movie-description').textContent = movieDescription;
                newWindow.document.getElementById('movie-lang').textContent = movieLang;

                

            };
        });
    });

    const genreFilters = document.querySelectorAll(".genre-filter");
    const movieItems = document.querySelectorAll(".movie-item");
    const movieList = document.querySelector(".movie-list");

    genreFilters.forEach(filter => {
        filter.addEventListener('click', function() {
            const selectedGenres = Array.from(genreFilters)
                .filter(checkbox => checkbox.checked)
                .map(checkbox => checkbox.value);

            movieList.innerHTML = ''; 

            movieItems.forEach(movieItem => {
                const movieGenre = movieItem.getAttribute('data-genre');
                if (selectedGenres.length === 0 || selectedGenres.includes(movieGenre)) {
                    movieList.appendChild(movieItem); 
                }
            });
        });
    });

    
});


