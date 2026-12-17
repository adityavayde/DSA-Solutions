# 186. 0 and 1 Knapsack

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/0-and-1-knapsack)

## Solved On
17 Dec 2026 at 10:26 am

---

## Problem Description

<div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1782043625_XoZTaUE5.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland"><span class="ImageSlider-module__5oY_MW__pagination">1 / 8</span></div><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h2 id="solution-toc-the-internet">The Internet</h2>

<p>
The Internet is a global system of interconnected computer networks that communicate with one another using the TCP/IP protocol suite. The most important phrase in this definition is <strong>interconnected networks</strong>. The Internet is not a single network, nor is it owned or controlled by a single company. Instead, it is formed by connecting together thousands of independently owned networks across the world.
</p>

<p>
This interconnected structure allows devices, organizations, cloud providers, universities, telecom companies, and Internet Service Providers (ISPs) to communicate seamlessly with one another. Whether you are accessing a website, sending a message, uploading a file, or streaming a video, your data travels through multiple interconnected networks before reaching its destination.
</p>

<h3 id="solution-toc-internet-a-network-of-networks">Internet: A Network of Networks</h3>

<p>
A common way to describe the Internet is as a <strong>network of networks</strong>. Individual networks can exist independently, but when they are interconnected and allowed to communicate with one another, they collectively form the Internet.
</p>

<p>
For example, consider an AWS region located in Mumbai and another AWS region located in New York. These regions communicate with each other using networking infrastructure such as fiber-optic links and undersea cables. Similarly, when a user sitting in Bengaluru accesses an application hosted inside an AWS region, the communication involves not only AWS infrastructure but also multiple other networking entities such as Internet Service Providers.
</p>

<p>
This highlights an important fact:
</p>

<ul>
<li>The Internet is not owned by a single company.</li>
<li>Different parts of the infrastructure are owned by different organizations.</li>
<li>Communication occurs across multiple interconnected networks.</li>
<li>Together, these networks form the global Internet.</li>
</ul>

<h3 id="solution-toc-who-contributes-to-the-internet">Who Contributes to the Internet?</h3>

<p>
The Internet is built and maintained by numerous organizations, each operating its own portion of the network infrastructure. These independent networks cooperate with one another to enable global communication.
</p>

<p>
Some major contributors include:
</p>

<ul>
<li><strong>Internet Service Providers (ISPs)</strong> such as Airtel and Jio.</li>
<li><strong>Cloud Providers</strong> such as AWS, Azure, and Google Cloud.</li>
<li><strong>Telecom Companies</strong> that provide networking infrastructure.</li>
<li><strong>Universities and Research Institutions</strong> operating campus networks.</li>
<li><strong>Enterprises and Organizations</strong> maintaining private corporate networks.</li>
</ul>

<p>
Since data often travels through infrastructure owned by multiple organizations, a common communication standard is required. This is where TCP/IP becomes important.
</p>

<h3 id="solution-toc-the-role-of-tcp-ip">The Role of TCP/IP</h3>

<p>
If different networks owned by different organizations need to communicate, they must all understand a common language. The Internet uses the <strong>TCP/IP protocol suite</strong> as that common language.
</p>

<p>
A useful analogy is human communication. People from different backgrounds can communicate effectively if they share a common language. Similarly, cloud providers, ISPs, telecom companies, universities, and enterprise networks can exchange data because they all follow the TCP/IP protocol suite.
</p>

<p>
TCP/IP defines the rules that allow devices and networks to communicate, exchange data, and understand each other's messages regardless of who owns the underlying infrastructure.
</p>

<h3 id="solution-toc-how-does-your-home-connect-to-the-internet">How Does Your Home Connect to the Internet?</h3>

<p>
Whenever you access a website, send a message, or use an online service, your request follows a sequence of networking components before reaching its destination.
</p>

<p>
The typical communication flow is:
</p>

<p></p></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 9" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1781938165_P0d5ynQO.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 9</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><p></p>

<h4>Step 1: Device to Home Router</h4>

<p>
Your laptop, smartphone, or other device connects to a home router using either Wi-Fi or a LAN cable. The home router acts as the gateway between your local network and the Internet.
</p>

<h4>Step 2: Home Router to ISP</h4>

<p>
The home router forwards data to your Internet Service Provider through a physical communication medium such as a fiber-optic cable.
</p>

<p>
Inside the fiber-optic cable, data is converted into light pulses. These light pulses travel through the fiber at extremely high speeds and are converted back into digital data at the receiving end.
</p>

<h4>Step 3: ISP to the Internet</h4>

<p>
Once the request reaches the ISP router, the ISP determines where the data needs to go. The destination could be a WhatsApp server, a website hosted in AWS, a cloud application, or any other online service.
</p>

<p>
The ISP then forwards the request through larger Internet infrastructure until it reaches the desired network.
</p>

<h4>Step 4: Destination Server</h4>

<p>
Eventually, the request reaches the server hosting the application or service. The server processes the request and sends a response back through a similar path.
</p>

<h3 id="solution-toc-internet-service-providers-isps">Internet Service Providers (ISPs)</h3>

<p>
An Internet Service Provider (ISP) is an organization that provides users with access to the Internet. ISPs act as the bridge between home networks and the broader Internet infrastructure.
</p>

<p>
Examples of ISPs include:
</p>

<ul>
<li>Airtel</li>
<li>Jio</li>
<li>BSNL</li>
<li>ACT</li>
</ul>

<p>
Without an ISP, a home network would remain isolated and would not be able to communicate with external networks across the Internet.
</p>

<h3 id="solution-toc-backbone-networks">Backbone Networks</h3>

<p>
Backbone Networks form the core infrastructure of the Internet. They are extremely high-capacity networks responsible for carrying enormous volumes of traffic across large geographical distances.
</p>

<p>
To understand why backbone networks are needed, consider the connection between a home router and an ISP router. The fiber connecting a single home to an ISP carries a relatively limited amount of traffic because it serves only one household. There is no need to install extremely expensive infrastructure for such a connection.
</p>

<p>
However, once traffic from thousands or millions of users is aggregated together, the amount of data becomes enormous. At that scale, high-capacity backbone infrastructure becomes necessary.
</p>

<p>
Backbone networks are designed to:
</p>

<ul>
<li>Carry massive amounts of Internet traffic.</li>
<li>Connect major ISPs and data centers.</li>
<li>Connect countries and continents.</li>
<li>Provide high-speed long-distance communication.</li>
<li>Ensure reliable and redundant connectivity.</li>
</ul>

<h3 id="solution-toc-highway-analogy-for-backbone-networks">Highway Analogy for Backbone Networks</h3>

<p>
A useful way to understand backbone networks is through a transportation analogy.
</p>

<ul>
<li>Your home network is like a local street.</li>
<li>Your ISP network is like a city road.</li>
<li>The Internet backbone is like a multi-lane express highway.</li>
</ul>

<p>
Small roads are sufficient for local traffic, but long-distance travel between cities requires large highways capable of handling heavy traffic efficiently. Similarly, backbone networks act as the Internet's express highways, carrying huge volumes of data between major networks across the world.
</p>

<h3 id="solution-toc-key-takeaways">Key Takeaways</h3>

<ul>
<li>The Internet is a global system of interconnected networks.</li>
<li>No single company owns the Internet.</li>
<li>ISPs, cloud providers, telecom companies, universities, and enterprises all contribute to the Internet.</li>
<li>TCP/IP acts as the common language used for communication.</li>
<li>Home devices connect to the Internet through routers and ISPs.</li>
<li>Fiber-optic cables transmit data using light pulses.</li>
<li>Backbone networks form the high-capacity core infrastructure of the Internet.</li>
<li>Backbone networks enable communication across countries and continents.</li>
</ul></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
