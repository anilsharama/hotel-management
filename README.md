<img width="948" height="600" alt="image" src="https://github.com/user-attachments/assets/4bee88be-0f6a-4956-8595-f583f9ed389a" />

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
