> [!IMPORTANT]
> **This is an unofficial Minecraft 26.3 (Fabric / Create Fly) port, made with AI.**
> The porting work (code changes, data conversion and test runs) was done by **Claude**, an AI model by
> Anthropic, directed by the owner of this repository. Treat the code as AI-written: it has not had a
> line-by-line human review.
>
> It is not made or endorsed by the original author. Please report problems with this port here, not to them.
>
> - **Started from:** [SerpensSolida/CreateTransmission](https://github.com/SerpensSolida/CreateTransmission) 1.2.2 (NeoForge 1.21.1)
> - **Changes:** ported to Fabric 26.3 and Create Fly 6.0.9-3; the server config is now `config/createtransmission.properties`
> - **Testing:** rotation checked on a test server; drawing, encasing and Ponder checked on a test client; not yet played by a person
> - **Art:** the original mod's. The chain textures are edited from Create's belt textures, used under Create's earlier MIT
>   license (see `LICENSE-Create-textures`).
> - **License:** MIT, as before (see `LICENSE`). The chain textures are edited from Create's belt textures, used under
>   Create's earlier MIT license (see `LICENSE-Create-textures`)
> - **Modified:** December 2026

## This port

- Needs Create Fly 26.3-6.0.9-3 or newer 6.0.x, and Fabric API.
- `placing_check=false` in `config/createtransmission.properties` allows chains away from belts. The file is read at
  startup and is not sent from server to client, so set it the same on both.
- Build with Java 25: `./gradlew build`.

The original author's description follows.

# Create: Transmission!

This addon for create adds the Transmission Chain! Its a useful block that can be used to transfer rotational power between belt.

It can be used to connect right angle belts, consecutive belts and even belts that are on top of each other!

![](https://media.forgecdn.net/attachments/description/1354280/description_206dec95-bb0f-4902-9a1c-8c04cde6ea5d.gif)

It is designed to simplify belt powering and avoid cluncky setup with gearboxes and encased chain drives without making them obsolete! The transmission chain in fact can be only placed on belts!


Here are some examples of the improvements:

![](https://media.forgecdn.net/attachments/description/null/description_053a5d14-0bd6-423e-b8fc-e3c432a95728.png)

![](https://media.forgecdn.net/attachments/description/null/description_3cbaa15c-ea47-47aa-b758-cb92db420d87.png)

![](https://media.forgecdn.net/attachments/description/null/description_8db55b6b-a83f-4e1d-a426-d35e11b7700e.png)

![](https://media.forgecdn.net/attachments/description/null/description_67faabc5-d517-48e4-ab15-ff9f010b834d.png)

![](https://media.forgecdn.net/attachments/description/null/description_ccc25b24-e4ba-4940-b53f-6ee19fa6566f.png)

It can also be encased like belts!

![](https://media.forgecdn.net/attachments/description/null/description_971272f1-3035-4e10-a15e-9c7fd0fe1805.png)  
I hope you will enjoy my mod! Have fun!

![](https://media.forgecdn.net/attachments/description/null/description_1e8c87e3-831e-4187-9374-59ac8179c0c6.gif)