<template>
    <h1>Top Reviews:</h1>
    <div class="review__list">
        <div class="review">
            <div>
                <img class="review__profile-icon" src="/public/images/pfp.png"/>
            </div>
            <div class="review__content">
                <div class="review__header">
                    <h2 class="review__name">Jake H.</h2>
                    <div class="review__stars">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                    </div>
                </div>
                <h4 class="review__title">I met my wife at this restaurant!</h4>
                <p class="review__description">
                    I ended up meeting my future wife at this restaurant, the service was great, the food was delicious and the atmosphere amazing!
                </p>
                <p class="review__time">Reviewed 2 days ago</p>
                <p class="review__helpful">3 people found this helpful</p>
            </div>
        </div>

        <div class="review">
            <div>
                <img class="review__profile-icon" src="/public/images/pfp.png"/>
            </div>
            <div class="review__content">
                <div class="review__header">
                    <h2 class="review__name">Bella Doe</h2>
                    <div class="review__stars">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                        <img class="review__star" src="/public/images/star.png">
                    </div>
                </div>
                <h4 class="review__title">Quality food and good service</h4>
                <p class="review__description">
                    I had a good meal at this restaurant and would 100% recommend it to anyone who likes good mexican food. The Tamales were delicious!
                </p>
                <p class="review__time">Reviewed 24 days ago</p>
                <p class="review__helpful">5 people found this helpful</p>
            </div>
        </div>
    </div>
</template>

<style scoped>
    .review__list {
        display: flex;
        flex-direction: column;
        row-gap: 2rem;
        margin-top: 50px;
    }

    .review {
        display: flex;
        padding: 1rem;
        gap: 1rem;
        border: 0.6px solid rgba(0, 0, 0, 0.3);
        border-radius: 5px;
        background-color: white;
        box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.2);
        transition: transform 0.3s ease;
    }

    .review:hover {
        box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.6);
        cursor: pointer;
        transform: translateY(-5px);
    }

    .review__profile-icon {
        width: 60px;
        height: 60px;
        border-radius: 50%;
        object-fit: cover;
    }

    .review__content {
        flex-grow: 1;
    }

    .review__name {
        font-size: 1.7rem;
        font-weight: bold;
    }

    .review__header {
        display: flex;
        margin-right: 50px;
        justify-content: space-between;
    }

    .review__stars {
        display: flex;
        column-gap: 0.7rem;
        margin-top: 0.5rem;
    }

    .review__star {
        width: 50px;
        height: 50px;
    }

    .review__title {
        font-size: 1.3rem;
        color: rgb(51, 51, 51);
    }

    .review__description {
        margin-top: 0.5rem;
        font-size: 0.9rem;
        color: #555;
    }

    .review__time {
        margin-top: 0.5rem;
        font-size: 0.8rem;
        color: #888;
    }

    .review__helpful {
        margin-top: 0.5rem;
        font-size: 0.8rem;
        font-weight: bold;
        color: #333;
    }
</style>
