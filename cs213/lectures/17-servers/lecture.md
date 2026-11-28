---
marp: true
theme: lecture
paginate: true
---

<style>
.small-table table { font-size: 0.8em; }
/* Answer choices for the Predict slides, all on one line. */
.choices { display: flex; gap: 48px; }
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# What Is a Server?

Colan Biemer

---

## A Computer in 1961

<center>

![h:440](examples/images/ibm-7090.jpg)

</center>

An IBM 7090. MIT had one of these, and so did NASA, where this photo was taken.

<span class="credit">Photo: [NASA Ames Research Center](https://commons.wikimedia.org/wiki/File:IBM_7090_computer.jpg), public domain</span>

---

## Terminals

![bg right:45%](examples/images/flexowriter.jpg)

To use a computer (after punched cards), you used a **terminal**: a keyboard and a printer, wired to the computer. You typed your program in, ran it, and the answer printed out in front of you.

<span class="credit">Photo: [Godfrey Manning](https://commons.wikimedia.org/wiki/File:Flexowriter.JPG), CC BY 3.0</span>

---

## Programming One at a Time

The computer had one terminal, so only one person could use it at a time. To get a turn, you needed to sign up with a sheet where you could reserve access for an hour. You would write your program beforehand by hand. Then, the first part of your hour went to typing in your program as fast as you could, and the remaining time went to thinking and fixing bugs [[1]](#46).

---

## Time-Sharing: The Idea

![bg right:35%](examples/images/john-mccarthy.jpg)

In 1959, John McCarthy proposed time-sharing at MIT: wire many terminals to one computer, and let everyone use it at once [[2]](#46).

Most of the time spent on a program goes to thinking and typing. So while you typed, the computer could run other people's programs. When you sent a command, it got its turn, and the answer came back in a second or two.

<span class="credit">Photo: John McCarthy in 2006, by [null0](https://commons.wikimedia.org/wiki/File:John_McCarthy_Stanford.jpg), CC BY-SA 2.0</span>

---

## Time-Sharing: The First System

![bg right:35%](examples/images/fernando-corbato.jpg)

In 1961, Fernando Corbató, Marjorie Merwin-Daggett, and Robert Daley built time-sharing at MIT: the Compatible Time-Sharing System, or CTSS [[3, 4]](#46).

This allowed multiple people to sit at their own terminal, wired to the one computer. It was like they had their own personal computer.

Fernando Corbató later won the Turing Award, computing's highest prize, largely for this work.

<span class="credit">Photo: Fernando Corbató, by [Jason Dorfman, MIT CSAIL](https://commons.wikimedia.org/wiki/File:Fernando_Corbato.jpg), CC BY-SA 3.0</span>

---

## Taking Turns

Some programs took minutes (or longer), not seconds. If the computer ran one program to the end, everyone else would wait, and everyone would be back to waiting their turn.

So the computer never ran anything to the end in one go. Instead it went round and round [[3]](#46):

1. Run one person's program for a fraction of a second.
2. Save exactly where it stopped.
3. Move to the next person's, and come back to this one later.

---

## Processes

A running program is called a **process**. Laptops still do this: the browser, the music, and the code editor look like they run at once, but they take turns, thousands of times a second.

---

## Time Sharing -> Server

- One computer, always on
- Many people using it at once
- Data kept for each person

Servers are extremely similar.

---

## 1958: ARPA

- 1957: the Soviet Union launches Sputnik, the first satellite, and catches the US off guard [[5]](#46).
- 1958: the US creates **ARPA** (Advanced Research Projects Agency), a military agency that pays for research far beyond what the military needs right now [[5]](#46).
- 1960s: ARPA pays for time-sharing computers in three places: MIT, UC Berkeley, and the System Development Corporation (SDC), a defense company in Santa Monica [[6]](#46).

---

## Terminals Far Away

With a **leased line**, a terminal could be far away from its computer. A leased line is a phone line rented full time, always connecting the same two places.

ARPA was paying SDC to build time-sharing, and wanted researchers at UC Berkeley to try it out and report back. So ARPA gave Berkeley a Teletype and a leased line to SDC's computer in Santa Monica. What was typed in Berkeley ran in Santa Monica [[6]](#46).

---

## 1966: Three Terminals

![bg right:35%](examples/images/bob-taylor.jpg)

In 1966, Bob Taylor took charge of ARPA's computer research, from an office in the Pentagon, near Washington, DC [[6, 7]](#46). 

He had three terminals, one for each of the three computers. Each reached its computer over the phone network and had its own commands [[8, 9]](#47).

<span class="credit">Photo: Bob Taylor in 2008, by [Gardner Campbell](https://commons.wikimedia.org/wiki/File:Bob_Taylor_in_2008.jpg), CC BY-SA 2.0</span>

---

## One Terminal

If he was talking with someone in Santa Monica and wanted to bring in someone at MIT, he had to get up, walk to the MIT terminal, and log in again [[8]](#47).

His thought: "There ought to be one terminal that goes anywhere you want to go" [[8]](#47). That idea became ARPANET.

---

## 1969: ARPANET

![bg right:40%](examples/images/arpanet-imp.jpg)

The first four sites on **ARPANET**:

- UCLA
- Stanford Research Institute (SRI)
- UC Santa Barbara
- University of Utah

Each site got a box like this one to pass messages between computers.

<span class="credit">Photo: an IMP, by [Steve Jurvetson](https://commons.wikimedia.org/wiki/File:ARPANET_first_router.jpg), CC BY 2.0</span>

---

## The First Message

<center>

![h:400](examples/images/imp-log.jpg)

</center>

On October 29, 1969, a student at UCLA tried to log in to SRI's computer. He typed `L`, then `O`, and SRI's computer crashed. An hour later he tried again, and the log records it: "Talked to SRI host to host" [[8]](#47).

<span class="credit">Photo: [Andrew Adams](https://commons.wikimedia.org/wiki/File:The_IMP_Log_The_Very_First_Message_Sent_on_the_Internet_(6293913865).jpg), CC BY-SA 2.0</span>

---

## ARPANET in the 1970s

<center>

![h:440](examples/images/arpanet-1970s.png)

</center>

By the mid-1970s, ARPANET reached from Hawaii to London [[8]](#47).

<span class="credit">Map: [Semaforo GMS](https://commons.wikimedia.org/wiki/File:Arpanet_in_the_1970s.png), CC BY-SA 4.0</span>

---

## 1971: Email

![bg right:35%](examples/images/ray-tomlinson.jpg)

In 1971, Ray Tomlinson, a programmer, sent the first email over a network [[8]](#47).

By 1973, three-quarters of ARPANET's traffic was email [[8]](#47). 

<span class="credit">Photo: Ray Tomlinson in 2004, by [Andreu Veà, WiWiW.org](https://commons.wikimedia.org/wiki/File:Ray_Tomlinson.jpg), CC BY-SA 3.0</span>

---

## 1974: One File for Every Name

![bg right:35%](examples/images/elizabeth-feinler.jpg)

Computers on ARPANET found each other by number, called an **address**. Names were for people.

At first, every name and number was in one file, called `HOSTS.TXT`. It was kept by the Network Information Center at SRI (Stanford Research Institute) in Menlo Park, California. Elizabeth Feinler ran the center, and her team updated the file almost every day [[10]](#47).

Every computer downloaded a copy from SRI's machine [[11]](#47).

<span class="credit">Photo: Elizabeth Feinler in 2011, by [Elizabeth Feinler](https://commons.wikimedia.org/wiki/File:ElizabethFeinler-2011.jpg), CC BY-SA 3.0</span>

---

## 1983: One Set of Rules

Through the 1970s, more networks appeared. Each had its own rules for sending a message: where the address goes, how long a message can be, and what to do if one gets lost. A message sent by one network's rules made no sense on another, so they couldn't talk to each other [[12]](#47).

On January 1, 1983, ARPANET switched to one shared set of rules, called **[TCP/IP](https://en.wikipedia.org/wiki/Internet_protocol_suite)**. Any network that followed them could join [[12, 13]](#47).

A network of networks is an *inter*-net. This one grew into **the internet**.

---

## Domain Name System

![bg right:35%](examples/images/paul-mockapetris.jpg)

On the internet, a computer's number is called an **IP address**. As the internet grew, one file of every name and number couldn't keep up.

In 1983 came **DNS** (Domain Name System), designed by Paul Mockapetris: the list split up over many servers, each in charge of its own part [[11]](#47). 

<span class="credit">Photo: Paul Mockapetris in 2013, by [Jordiipa](https://commons.wikimedia.org/wiki/File:Paul_Mockapetris.JPG), CC BY-SA 3.0</span>

---

## 1989: CERN Forgets

[CERN](https://home.cern/science/computing/the-birth-of-the-web/short-history-web/) is a physics lab near Geneva, with thousands of scientists from all over the world. In 1989, it had a problem: it kept forgetting things.

- People came for a couple of years, then left, and what they knew left with them.
- Every group had different computers, with different commands and different files.
- Even notes that were written down often couldn't be found [[14]](#48).

Tim Berners-Lee, a programmer there, wrote a [proposal](https://www.w3.org/History/1989/proposal.html) to fix it. Its first section is called "Losing Information at CERN."

---

## Tim Berner-Lee's Idea

His idea had three parts [[14]](#48):

1. Keep information on a computer that is always on.
2. Let any kind of computer ask for it, using the same simple rules.
3. Let a page link to a page on a different computer.

His boss, Mike Sendall, wrote three words on the cover: *"Vague but exciting..."* [[15]](#48) That was enough to let him keep going. He called it the World Wide Web.

---

## 1990: The First Web Server

![bg right:40%](examples/images/first-web-server.jpg)

At the end of 1990, it worked [[16]](#48). The server was an ordinary desktop computer, a NeXT, in his office, with a handwritten label:

> This machine is a server. DO NOT POWER IT DOWN!!

For a while, it was the only web server there was. Turning it off turned off the web.

<span class="credit">Photo: [Coolcaesar](https://commons.wikimedia.org/wiki/File:First_Web_Server.jpg), CC BY-SA 3.0</span>

---

## Client and Server

- A **server** is a program that stays running.
- A **client** is a program that talks to a server.
- The computer a server runs on is called a server too.

---

## A Request and a Response

![w:1080](examples/diagrams/request-response.svg)

The client sends one **request**, and the server sends back one **response**. The client always goes first. The rules for these messages are called **HTTP**, the letters at the front of a web address. The **S** in HTTPS means the messages are encrypted on the way.

---

## When the Answer Is No

Each response comes with a number that says how it went.

<div class="small-table">
<center>

| Number | What it is   | Who has the problem? |
| ------ | ------------ | -------------------- |
| 200    | Success      | nobody               |
| 301    | Moved        | nobody               |
| 403    | Forbidden    | the client           |
| 404    | Not Found    | the client           |
| 500    | Server Error | the server           |

</center>
</div>

A popular story says 404 was a room at CERN. There was no room 404: a 4 means the client made the mistake [[17]](#48). **Try it:** type nonsense after a site's name, like `/asdfgh`. There are [dozens more codes](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Status).

---

## 1993: The Same Page for Everyone

The first servers only sent files, and a file is the same for everyone. That's a **static** page. This course site is static.

People wanted search boxes, forms, and today's news. So in 1993, servers learned to run a small program for each request and send back what it made [[18]](#48). That's a **dynamic** page. Two people open the same Instagram address at the same moment and get different photos.

To make a page for you, the server needs to know who you are and what you follow. Where does it keep all that?

---

## Where the Data Lives

![w:1080](examples/diagrams/database.svg)

A **database** is a program whose job is to store data and find it fast. The browser never talks to it. Everything goes through the server, which decides what you're allowed to see.

---

## 1994: The Shopping Cart Forgets

HTTP is **stateless**: each request stands alone. For an online store, that's a disaster. With every click, the server forgot what was in your cart.

In 1994, Lou Montulli at Netscape was building a store and [invented the **cookie**](https://en.wikipedia.org/wiki/Lou_Montulli): a bit of text the server hands your browser, which the browser sends back with every request after. Now the server knows it's you.

It works like a wristband at a concert: checked once, then shown at every door. Anyone who steals it gets in too.

**Try it:** on a news site, open DevTools, click **Application**, then **Cookies**. How many did it leave?

---

## Predict: A One-Dollar Laptop

Once servers took money, people started lying to them.

Two stores sell the same laptop for $900. On both, you open DevTools, change the price on the page to $1, and click **Buy**. Store A charges you $900. Store B charges you $1. What's different?

<div class="choices">

**A.** Store B's page

**B.** Store B's server

**C.** Your browser

**D.** The laptop

</div>

---

## Answer: A One-Dollar Laptop

**B.** The page is your copy, so you changed it the same way on both, and both sent $1.

- Store A's server ignores the price you send and looks it up in its database. You pay **$900**.
- Store B's server believes you. You pay **$1**.

The browser is the customer's side of the counter. Checks there [help honest people](../16-js-form-validation/lecture.html#3) fix typos. Checks on the server protect the store.

You can't read the server's code, only its answers. So passwords, prices, and grades live there: anything secret sent to the browser isn't secret anymore.

---

## Predict: Change One Number

In 2019, a company that handles home sales showed you your own document at an address ending in `doc=1234`. You change it to `doc=1235`.

What do you see?

<div class="choices">

**A.** An error

**B.** Your document again

**C.** A stranger's document

**D.** The login page

</div>

---

## Answer: Change One Number

**C.** The company was First American, and about [885 million documents](https://krebsonsecurity.com/2019/05/first-american-financial-corp-leaked-hundreds-of-millions-of-title-insurance-records/) were open this way: bank records, Social Security numbers, and driver's licenses, going back to 2003.

A server should ask two questions every time:

- **Authentication**: who are you? A password or a cookie answers this.
- **Authorization**: are you allowed to see this? Only the server can answer.

First American's server asked neither. A stranger found it by changing one digit, the same way you did.

---

## Late 1990s: Knocked Over by a Link

A small site gets a link from a popular news site. Thousands of people click at once. The one computer behind the small site can't answer them all, and it goes down.

It happened so often to sites linked from the news site Slashdot that it got a name: being [**Slashdotted**](https://en.wikipedia.org/wiki/Slashdot_effect).

Being popular could knock a site offline.

---

## Sharing the Work

![w:960](examples/diagrams/load-balancer.svg)

One computer can answer only so many requests at once. A **load balancer** spreads them over many servers with the same program. If one breaks, the rest keep answering, and nobody notices.

---

## Predict: New York to Sydney

A perfect server in Sydney answers instantly. You click a link in New York, about 16,000 km away, over a perfect cable.

What's the soonest you could hear back?

<div class="choices">

**A.** 0.0016 seconds

**B.** 0.016 seconds

**C.** 0.16 seconds

**D.** 1.6 seconds

</div>

---

## Answer: New York to Sydney

**C.** Light in a glass cable goes about 200,000 km each second. That's 0.08 seconds there and 0.08 back, and no better computer can fix it.

It really is a cable. Over [99% of the data between continents](https://blog.telegeography.com/2023-mythbusting-part-3) goes through cables on the ocean floor, and almost none by satellite. **Try it:** [submarinecablemap.com](https://www.submarinecablemap.com) shows them all.

It also adds up. If a page needs ten trips, one after another, that's over a second and a half of waiting for light.

---

## 1998: The World Wide Wait

The web was so slow that people joked WWW stood for World Wide Wait. Tim Berners-Lee challenged researchers at MIT to fix it, and in 1998, two of them started [Akamai](https://www.akamai.com/company/company-history).

Nobody can make light faster, so they made the trip shorter. A **CDN** (content delivery network) keeps copies of files on servers all over the world, and each request goes to a close one.

- You used one: your pages loaded [Bootstrap from a CDN](../07-css-bootstrap/lecture.html).
- It's also why a popular show starts right away. The video is likely on a server near you.

---

## 2004: The Whole Page, or Only the Data

![w:940](examples/diagrams/page-or-data.svg)

With [server-side rendering](../08-js-intro/lecture.html#8), any change meant a new page. Gmail (2004) and Google Maps (2005) asked the server for only what changed, and [put it on the page](../13-js-forms-dom/lecture.html#34) [[19]](#48).

---

## Web APIs

A server that answers with data instead of pages is called a **web API**. Its clients are programs, not people.

- A weather company runs one web API. Its website, its phone app, and a smart speaker all ask it.
- A pizza shop's site shows a map. The shop didn't make the map: its page asks a map company's API.
- A "Sign in with Google" button asks one of Google's APIs who you are.

An API is like the menu at the restaurant: a list of what you can ask for, with no word about how the kitchen makes it.

---

## 2006: Renting Servers

A store needs enough servers for its busiest day, and most sit idle the rest of the year. Owning them means a building, power, and people to fix them.

In 2006, Amazon started [renting out servers](https://aws.amazon.com/about-aws/our-origins/) by the hour. That's the **cloud**: someone else's computers. Microsoft and Google do it too.

- A shop can rent 100 servers for a holiday sale, and give back 98 the next day.
- When Facebook bought Instagram for $1 billion in 2012, Instagram had 13 employees [[20]](#48), and its servers were [rented from Amazon](https://instagram-engineering.com/what-powers-instagram-hundreds-of-instances-dozens-of-technologies-adf2e22da2ad).

The trade: it's their building, so when they have a bad day, so do you.

---

## Data Centers

The cloud lives in buildings full of servers, called **data centers**. Their hardest problems aren't about code:

- **Power**: batteries and generators take over if the lights go out.
- **Heat**: every server is a small heater, so cooling never stops.
- **Parts**: with thousands of machines, something breaks every day. Microsoft once sealed 864 servers in a tube [under the sea](https://www.microsoft.com/en-us/research/project/natick/), and they broke one-eighth as often.

In 2024, data centers used about [1.5% of the world's electricity](https://www.iea.org/reports/energy-and-ai/executive-summary). The International Energy Agency expects nearly 3% by 2030, mostly because of AI.

---

## 2021: Where Did Facebook Go?

On October 4, Facebook, Instagram, and WhatsApp were gone for about six hours. The servers were on the whole time. Remember DNS?

1. During routine maintenance, one command [disconnected Facebook's data centers](https://engineering.fb.com/2021/10/05/networking-traffic/outage/) from each other by mistake. A tool meant to catch bad commands had a bug.
2. Facebook's DNS servers couldn't reach the data centers, so they took themselves offline. Nobody could look up where Facebook was.
3. Facebook's own tools used the same network. Engineers couldn't fix it from their desks, and [some badges stopped opening doors](https://www.snopes.com/news/2021/10/05/cause-facebook-outage-2021/).

---

## 2025: One Landlord

Amazon rents out the cloud, and many companies rent from the same region, in Virginia. On October 20:

1. Two copies of a program that keeps DNS up to date got out of step, and one [erased the address of a database](https://www.infoq.com/news/2025/11/aws-dynamodb-outage-postmortem) that many other services use.
2. Apps that depended on it failed, then apps that depended on those.
3. Snapchat and Slack [had trouble](https://www.thousandeyes.com/blog/aws-outage-analysis-october-20-2025) along with many others, for up to 15 hours.

These companies share no code and don't know each other. They had a landlord in common.

---

## Still the Job

![bg right:45%](examples/images/first-web-server.jpg)

> This machine is a server. DO NOT POWER IT DOWN!!

Facebook in 2021 and Amazon in 2025 were the same label, broken.

Every site you opened today has people awake right now, keeping that promise.

<span class="credit">Photo: [Coolcaesar](https://commons.wikimedia.org/wiki/File:First_Web_Server.jpg), CC BY-SA 3.0</span>

---

## References

<div class="references">

[1] S. Levy, *Hackers: Heroes of the Computer Revolution*. Garden City, NY, USA: Anchor Press/Doubleday, 1984.

[2] J. McCarthy, "A time sharing operator program for our projected IBM 709," memorandum to P. M. Morse, Jan. 1, 1959. [Online]. Available: [https://www-formal.stanford.edu/jmc/history/timesharing-memo/timesharing-memo.html](https://www-formal.stanford.edu/jmc/history/timesharing-memo/timesharing-memo.html)

[3] F. J. Corbató, M. Merwin-Daggett, and R. C. Daley, "An experimental time-sharing system," in *Proc. Spring Joint Comput. Conf.*, New York, NY, USA: ACM, 1962, pp. 335–344, doi: [10.1145/1460833.1460871](https://doi.org/10.1145/1460833.1460871).

[4] D. Walden and T. Van Vleck, Eds., *The Compatible Time-Sharing System (1961–1973): Fiftieth Anniversary Commemorative Overview*. Washington, DC, USA: IEEE Comput. Soc., 2011. [Online]. Available: [https://history.computer.org/pubs/2011-06-ctss.pdf](https://history.computer.org/pubs/2011-06-ctss.pdf)

[5] "DARPA," *Wikipedia*. [Online]. Available: [https://en.wikipedia.org/wiki/DARPA](https://en.wikipedia.org/wiki/DARPA) (accessed Nov. 28, 2026).

[6] R. Taylor, "An interview with Robert Taylor," interviewed by W. Aspray, Charles Babbage Inst., Univ. of Minnesota, Minneapolis, MN, USA, OH 154, Feb. 28, 1989. [Online]. Available: [https://conservancy.umn.edu/server/api/core/bitstreams/98f38a6e-c912-4146-8437-ec922687f0fb/content](https://conservancy.umn.edu/server/api/core/bitstreams/98f38a6e-c912-4146-8437-ec922687f0fb/content)

[7] R. W. Taylor, "Oral history of Robert (Bob) W. Taylor," interviewed by P. McJones, Computer History Museum, Mountain View, CA, USA, CHM Ref. X5059.2009, Oct. 2008. [Online]. Available: [https://archive.computerhistory.org/resources/access/text/2013/05/102702015-05-01-acc.pdf](https://archive.computerhistory.org/resources/access/text/2013/05/102702015-05-01-acc.pdf)

</div>

---

## References (cont.)

<div class="references">

[8] "ARPANET," *Wikipedia*. [Online]. Available: [https://en.wikipedia.org/wiki/ARPANET](https://en.wikipedia.org/wiki/ARPANET) (accessed Nov. 28, 2026).

[9] "Internet history of 1960s," Computer History Museum. [Online]. Available: [https://www.computerhistory.org/internethistory/1960s/](https://www.computerhistory.org/internethistory/1960s/) (accessed Nov. 28, 2026).

[10] "Elizabeth J. Feinler," *Wikipedia*. [Online]. Available: [https://en.wikipedia.org/wiki/Elizabeth_J._Feinler](https://en.wikipedia.org/wiki/Elizabeth_J._Feinler) (accessed Nov. 28, 2026).

[11] P. Mockapetris, "Domain names: Concepts and facilities," RFC 882, Nov. 1983. [Online]. Available: [https://www.rfc-editor.org/rfc/rfc882.html](https://www.rfc-editor.org/rfc/rfc882.html)

[12] B. M. Leiner *et al.*, "A brief history of the Internet," *ACM SIGCOMM Comput. Commun. Rev.*, vol. 39, no. 5, pp. 22–31, Oct. 2009, doi: [10.1145/1629607.1629613](https://doi.org/10.1145/1629607.1629613). [Online]. Available: [https://www.internetsociety.org/internet/history-internet/brief-history-internet/](https://www.internetsociety.org/internet/history-internet/brief-history-internet/)

[13] J. Postel, "NCP/TCP transition plan," RFC 801, Nov. 1981. [Online]. Available: [https://www.rfc-editor.org/rfc/rfc801.html](https://www.rfc-editor.org/rfc/rfc801.html)

</div>

---

## References (cont.)

<div class="references">

[14] T. Berners-Lee, "Information management: A proposal," CERN, Geneva, Switzerland, Mar. 1989. [Online]. Available: [https://www.w3.org/History/1989/proposal.html](https://www.w3.org/History/1989/proposal.html)

[15] J. Gillies, "Inventing the web," *symmetry*, Nov. 1, 2005. [Online]. Available: [https://web.archive.org/web/20160324051401/http://www.symmetrymagazine.org/article/november-2005/inventing-the-web](https://web.archive.org/web/20160324051401/http://www.symmetrymagazine.org/article/november-2005/inventing-the-web)

[16] "A short history of the Web," CERN. [Online]. Available: [https://home.cern/science/computing/the-birth-of-the-web/short-history-web/](https://home.cern/science/computing/the-birth-of-the-web/short-history-web/) (accessed Nov. 28, 2026).

[17] R. Fielding, M. Nottingham, and J. Reschke, Eds., "HTTP semantics," RFC 9110, Jun. 2022. [Online]. Available: [https://www.rfc-editor.org/rfc/rfc9110.html](https://www.rfc-editor.org/rfc/rfc9110.html)

[18] "Common Gateway Interface," *Wikipedia*. [Online]. Available: [https://en.wikipedia.org/wiki/Common_Gateway_Interface](https://en.wikipedia.org/wiki/Common_Gateway_Interface) (accessed Nov. 28, 2026).

[19] J. J. Garrett, "Ajax: A new approach to web applications," Adaptive Path, Feb. 18, 2005. [Online]. Available: [https://web.archive.org/web/20150910072359/http://adaptivepath.org/ideas/ajax-new-approach-web-applications/](https://web.archive.org/web/20150910072359/http://adaptivepath.org/ideas/ajax-new-approach-web-applications/)

[20] "Facebook is buying Instagram," NPR, Apr. 9, 2012. [Online]. Available: [https://www.npr.org/sections/thetwo-way/2012/04/09/150292381/facebook-is-buying-instagram](https://www.npr.org/sections/thetwo-way/2012/04/09/150292381/facebook-is-buying-instagram)

</div>

---

## Next Up: What Is TypeScript?

[What Is TypeScript?](../18-typescript/lecture.html)
