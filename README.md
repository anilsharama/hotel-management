<img width="948" height="1446" alt="image" src="https://github.com/user-attachments/assets/57f5ea3c-a4d6-4ade-b9c6-14efb5d5dca7" />


flowchart TD
    A["Client / Frontend"] --> B["Backend Services"]
    B --> C["Eureka Server"]
    C --> D["User Service"]
    C --> E["Hotel Service"]
    C --> F["Rating Service"]
    D <--> E
    E <--> F
    D --> G[("User Database")]
    E --> H[("Hotel Database")]
    F --> I[("Rating Database")]
