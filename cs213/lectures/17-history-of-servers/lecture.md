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

# A History of Servers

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

The computer had one terminal, so only one person could use it at a time. To get a turn, you needed to sign up with a sheet where you could reserve access for an hour. You would write your program beforehand by hand. Then, the first part of your hour went to typing in your program as fast as you could, and the remaining time went to thinking and fixing bugs [[1]](#35).

---

## Time-Sharing: The Idea

![bg right:35%](examples/images/john-mccarthy.jpg)

In 1959, John McCarthy proposed time-sharing at MIT: wire many terminals to one computer, and let everyone use it at once [[2]](#35).

Most of the time spent on a program goes to thinking and typing. So while you typed, the computer could run other people's programs. When you sent a command, it got its turn, and the answer came back in a second or two.

<span class="credit">Photo: John McCarthy in 2006, by [null0](https://commons.wikimedia.org/wiki/File:John_McCarthy_Stanford.jpg), CC BY-SA 2.0</span>

---

## Time-Sharing: The First System

![bg right:35%](examples/images/fernando-corbato.jpg)

In 1961, Fernando Corbató, Marjorie Merwin-Daggett, and Robert Daley built time-sharing at MIT: the Compatible Time-Sharing System, or CTSS [[3, 4]](#35).

This allowed multiple people to sit at their own terminal, wired to the one computer. It was like they had their own personal computer.

Fernando Corbató later won the Turing Award, computing's highest prize, largely for this work.

<span class="credit">Photo: Fernando Corbató, by [Jason Dorfman, MIT CSAIL](https://commons.wikimedia.org/wiki/File:Fernando_Corbato.jpg), CC BY-SA 3.0</span>

---

## Taking Turns

Some programs took minutes (or longer), not seconds. If the computer ran one program to the end, everyone else would wait, and everyone would be back to waiting their turn.

So the computer never ran anything to the end in one go. Instead it went round and round [[3]](#35):

1. Run one person's program for a fraction of a second.
2. Save exactly where it stopped.
3. Move to the next person's, and come back to this one later.

---

## Processes

A running program is called a **process**. Laptops still do this: the browser, the music, and the code editor look like they run at once, but they take turns, thousands of times a second.

---

## 1958: ARPA

- 1957: the Soviet Union launched Sputnik, the first satellite [[5]](#35).
- 1958: the US created **ARPA** (Advanced Research Projects Agency) [[5]](#35).<sup>1</sup>
- 1960s: ARPA paid for time-sharing computers in three places: MIT, UC Berkeley, and the System Development Corporation (SDC), a defense company in Santa Monica [[6]](#35).

<div class="footnote">1. ARPA was renamed DARPA (Defense Advanced Research Projects Agency) in 1972, back to ARPA in 1993, and to DARPA again in 1996 <a href="#35">[5]</a>.</div>

---

## Terminals Far Away

With a **leased line**, a terminal could be far away from its computer. A leased line is a phone line rented full time, always connecting the same two places.

ARPA was paying SDC to build time-sharing, and wanted researchers at UC Berkeley to try it out and report back. So ARPA gave Berkeley a Teletype and a leased line to SDC's computer in Santa Monica. What was typed in Berkeley ran in Santa Monica [[6]](#35).

---

## 1966: Three Terminals

![bg right:35%](examples/images/bob-taylor.jpg)

In 1966, Bob Taylor took charge of ARPA's computer research, from an office in the Pentagon, near Washington, DC [[6, 7]](#35).

He had three terminals, one for each of the three computers. Each reached its computer over the phone network and had its own commands [[8, 9]](#36).

<span class="credit">Photo: Bob Taylor in 2008, by [Gardner Campbell](https://commons.wikimedia.org/wiki/File:Bob_Taylor_in_2008.jpg), CC BY-SA 2.0</span>

---

## One Terminal

If he was talking with someone in Santa Monica and wanted to bring in someone at MIT, he had to get up, walk to the MIT terminal, and log in again [[8]](#36).

His thought: "There ought to be one terminal that goes anywhere you want to go" [[8]](#36). That idea became ARPANET.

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

![h:350](examples/images/imp-log.jpg)

</center>

On October 29, 1969, a student at UCLA tried to log in to SRI's computer. He typed `L`, then `O`, and SRI's computer crashed. An hour later he tried again, and the log records it: "Talked to SRI host to host" [[8]](#36).

<span class="credit">Photo: [Andrew Adams](<https://commons.wikimedia.org/wiki/File:The_IMP_Log_The_Very_First_Message_Sent_on_the_Internet_(6293913865).jpg>), CC BY-SA 2.0</span>

---

## ARPANET in the 1970s

<center>

![h:440](examples/images/arpanet-1970s.png)

</center>

By the mid-1970s, ARPANET reached from Hawaii to London [[8]](#36).

<span class="credit">Map: [Semaforo GMS](https://commons.wikimedia.org/wiki/File:Arpanet_in_the_1970s.png), CC BY-SA 4.0</span>

---

## 1971: Email

![bg right:35%](examples/images/ray-tomlinson.jpg)

In 1971, Ray Tomlinson, a programmer, sent the first email over a network [[8]](#36).

By 1973, three-quarters of ARPANET's traffic was email [[8]](#36).

<span class="credit">Photo: Ray Tomlinson in 2004, by [Andreu Veà, WiWiW.org](https://commons.wikimedia.org/wiki/File:Ray_Tomlinson.jpg), CC BY-SA 3.0</span>

---

## 1974: One File for Every Name

![bg right:35%](examples/images/elizabeth-feinler.jpg)

Computers on ARPANET found each other by number, called an **address**. Names were for people.

At first, every name and number was in one file, called `HOSTS.TXT`. It was kept by the Network Information Center at SRI (Stanford Research Institute) in Menlo Park, California. Elizabeth Feinler ran the center, and her team updated the file almost every day [[10]](#36).

Every computer downloaded a copy from SRI's machine [[11]](#36).

<span class="credit">Photo: Elizabeth Feinler in 2011, by [Elizabeth Feinler](https://commons.wikimedia.org/wiki/File:ElizabethFeinler-2011.jpg), CC BY-SA 3.0</span>

---

## 1983: One Set of Rules

Through the 1970s, more networks appeared. Each had its own rules for sending a message: where the address goes, how long a message can be, and what to do if one gets lost. A message sent by one network's rules made no sense on another, so they couldn't talk to each other [[12]](#36).

On January 1, 1983, ARPANET switched to one shared set of rules, called **[TCP/IP](https://en.wikipedia.org/wiki/Internet_protocol_suite)**. Any network that followed them could join [[12, 13]](#36).

A network of networks is an _inter_-net. This one grew into **the internet**.

---

## Domain Name System

![bg right:35%](examples/images/paul-mockapetris.jpg)

On the internet, a computer's number is called an **IP address**. As the internet grew, one file of every name and number couldn't keep up.

In 1983 came **DNS** (Domain Name System), designed by Paul Mockapetris: the list split up over many servers, each in charge of its own part [[11]](#36).

<span class="credit">Photo: Paul Mockapetris in 2013, by [Jordiipa](https://commons.wikimedia.org/wiki/File:Paul_Mockapetris.JPG), CC BY-SA 3.0</span>

---

## 1989: CERN Forgets

[CERN](https://home.cern/science/computing/the-birth-of-the-web/short-history-web/) is a physics lab near Geneva, with thousands of scientists from all over the world. In 1989, it had a problem: it kept forgetting things.

- People came for a couple of years, then left, and what they knew left with them.
- Every group had different computers, with different commands and different files.
- Even notes that were written down often couldn't be found [[14]](#37).

Tim Berners-Lee, a programmer there, wrote a [proposal](https://www.w3.org/History/1989/proposal.html) to fix it. Its first section is called "Losing Information at CERN."

---

## The World Wide Web

![bg right:35%](examples/images/tim-berners-lee.jpg)

His idea had three parts [[14]](#37):

1. Keep information on a computer that is always on.
2. Let any kind of computer ask for it, using the same simple rules.
3. Let a page link to a page on a different computer.

His boss, Mike Sendall, wrote three words on the cover: _"Vague but exciting..."_ [[15]](#37)

<span class="credit">Photo: Tim Berners-Lee in 2014, by [Paul Clarke](<https://commons.wikimedia.org/wiki/File:Sir_Tim_Berners-Lee_(cropped).jpg>), CC BY-SA 4.0</span>

---

## 1990: The First Web Server

![bg right:40%](examples/images/first-web-server.jpg)

At the end of 1990, it worked [[16]](#37). The server was an ordinary desktop computer, a NeXT, in his office, with a handwritten label:

> This machine is a server. DO NOT POWER IT DOWN!!

For a while, it was the only web server there was. Turning it off turned off the web.

<span class="credit">Photo: [Coolcaesar](https://commons.wikimedia.org/wiki/File:First_Web_Server.jpg), CC BY-SA 3.0</span>

---

## Aside: The Dark Web

![bg right:35%](examples/images/paul-syverson.jpg)

The **dark web** is made of websites that can be reached only through networks like Tor, which run on top of the internet and hide where each site and visitor is [[17]](#37).

Tor grew out of **onion routing**, invented in the mid-1990s by Paul Syverson and others at the US Naval Research Laboratory [[17]](#37).

<span class="credit">Photo: Paul Syverson in 2012, by [Jamie J. Hartman, U.S. Naval Research Laboratory](https://commons.wikimedia.org/wiki/File:Paul_Syverson.jpeg), public domain</span>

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

There are [dozens more codes](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Status).

---

## 1993: The Same Page for Everyone

![bg right:35%](examples/images/rob-mccool.jpg)

The first servers only sent files, and a file is the same for everyone. That's a **static** page.

In 1993, a new standard called **CGI** let a server run a program instead of sending a file. The server handed the program the request, and sent back whatever page the program printed [[18]](#37). That's a **dynamic** page.

To make a page for you, the server needs to know who you are and what you follow. Where does it keep all that?

<span class="credit">Photo: Rob McCool, from "[Mosaic and Netscape Engineer Rob McCool](https://www.youtube.com/watch?v=sAYGqzJsrrA)," Internet History Podcast (NOTE: I could find no other photos of McCool.)</span>

---

## Data Storage

![w:1080](examples/diagrams/database.svg)

A **database** (DB) stores data, and finds it fast. Typically, a DB is a server. Meaning, its client is the web server.

---

## 1995: The World Wide Wait

The web was slow before 1995, and it got slower as more people joined. People joked WWW stood for World Wide Wait.

Part of the wait is distance. Even light in a glass cable takes 0.16 seconds to go from New York to Sydney and back, and nobody can make light faster.

---

## 1998: Making the Trip Shorter

In 1995, Tim Berners-Lee challenged researchers at MIT to fix the wait. In 1998, two of them started [Akamai](https://www.akamai.com/company/company-history).

They couldn't make light faster, so they made the trip shorter. A **CDN** (content delivery network) keeps copies of files on servers all over the world, and each request goes to a close one.

- You used one: your pages loaded [Bootstrap from a CDN](../07-css-bootstrap/lecture.html).
- It's also why a popular show starts right away. The video is likely on a server near you.

---

## Late 1990s: Knocked Over by a Link

A small site gets a link from a popular news site. Thousands of people click at once. The one computer behind the small site can't answer them all, and it goes down.

It happened so often to sites linked from the news site Slashdot that it got a name: being [**Slashdotted**](https://en.wikipedia.org/wiki/Slashdot_effect).

---

## Sharing the Work

![w:960](examples/diagrams/load-balancer.svg)

A **load balancer** spreads requests over many servers, each running the same program. If one breaks, the rest keep answering requests, and nobody notices. (The broken one can even be restarted automatically.)

---

## 2004: The Whole Page, or Only the Data

![w:940](examples/diagrams/page-or-data.svg)

With [server-side rendering](../08-js-intro/lecture.html#8), any change meant a new page. Gmail (2004) and Google Maps (2005) asked the server for only what changed, and [put it on the page](../13-js-forms-dom/lecture.html#34) [[19]](#37).

A server that answers with data instead of pages is called a **web API**. A weather company's website, phone app, and smart speaker can all ask the same one.

---

## Next Up: What the Server Knows About You

[What the Server Knows About You](../18-what-servers-know/lecture.html)

---

## References

<div class="references">

[1] S. Levy, _Hackers: Heroes of the Computer Revolution_. Garden City, NY, USA: Anchor Press/Doubleday, 1984.

[2] J. McCarthy, "A time sharing operator program for our projected IBM 709," memorandum to P. M. Morse, Jan. 1, 1959. [Online]. Available: [https://www-formal.stanford.edu/jmc/history/timesharing-memo/timesharing-memo.html](https://www-formal.stanford.edu/jmc/history/timesharing-memo/timesharing-memo.html)

[3] F. J. Corbató, M. Merwin-Daggett, and R. C. Daley, "An experimental time-sharing system," in _Proc. Spring Joint Comput. Conf._, New York, NY, USA: ACM, 1962, pp. 335–344, doi: [10.1145/1460833.1460871](https://doi.org/10.1145/1460833.1460871).

[4] D. Walden and T. Van Vleck, Eds., _The Compatible Time-Sharing System (1961–1973): Fiftieth Anniversary Commemorative Overview_. Washington, DC, USA: IEEE Comput. Soc., 2011. [Online]. Available: [https://history.computer.org/pubs/2011-06-ctss.pdf](https://history.computer.org/pubs/2011-06-ctss.pdf)

[5] "DARPA," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/DARPA](https://en.wikipedia.org/wiki/DARPA) (accessed Nov. 28, 2026).

[6] R. Taylor, "An interview with Robert Taylor," interviewed by W. Aspray, Charles Babbage Inst., Univ. of Minnesota, Minneapolis, MN, USA, OH 154, Feb. 28, 1989. [Online]. Available: [https://conservancy.umn.edu/server/api/core/bitstreams/98f38a6e-c912-4146-8437-ec922687f0fb/content](https://conservancy.umn.edu/server/api/core/bitstreams/98f38a6e-c912-4146-8437-ec922687f0fb/content)

</div>

---

## References (cont.)

<div class="references">

[7] R. W. Taylor, "Oral history of Robert (Bob) W. Taylor," interviewed by P. McJones, Computer History Museum, Mountain View, CA, USA, CHM Ref. X5059.2009, Oct. 2008. [Online]. Available: [https://archive.computerhistory.org/resources/access/text/2013/05/102702015-05-01-acc.pdf](https://archive.computerhistory.org/resources/access/text/2013/05/102702015-05-01-acc.pdf)

[8] "ARPANET," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/ARPANET](https://en.wikipedia.org/wiki/ARPANET) (accessed Nov. 28, 2026).

[9] "Internet history of 1960s," Computer History Museum. [Online]. Available: [https://www.computerhistory.org/internethistory/1960s/](https://www.computerhistory.org/internethistory/1960s/) (accessed Nov. 28, 2026).

[10] "Elizabeth J. Feinler," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Elizabeth_J._Feinler](https://en.wikipedia.org/wiki/Elizabeth_J._Feinler) (accessed Nov. 28, 2026).

[11] P. Mockapetris, "Domain names: Concepts and facilities," RFC 882, Nov. 1983. [Online]. Available: [https://www.rfc-editor.org/rfc/rfc882.html](https://www.rfc-editor.org/rfc/rfc882.html)

[12] B. M. Leiner _et al._, "A brief history of the Internet," _ACM SIGCOMM Comput. Commun. Rev._, vol. 39, no. 5, pp. 22–31, Oct. 2009, doi: [10.1145/1629607.1629613](https://doi.org/10.1145/1629607.1629613). [Online]. Available: [https://www.internetsociety.org/internet/history-internet/brief-history-internet/](https://www.internetsociety.org/internet/history-internet/brief-history-internet/)

</div>

---

## References (cont.)

<div class="references">

[13] J. Postel, "NCP/TCP transition plan," RFC 801, Nov. 1981. [Online]. Available: [https://www.rfc-editor.org/rfc/rfc801.html](https://www.rfc-editor.org/rfc/rfc801.html)

[14] T. Berners-Lee, "Information management: A proposal," CERN, Geneva, Switzerland, Mar. 1989. [Online]. Available: [https://www.w3.org/History/1989/proposal.html](https://www.w3.org/History/1989/proposal.html)

[15] J. Gillies, "Inventing the web," _symmetry_, Nov. 1, 2005. [Online]. Available: [https://web.archive.org/web/20160324051401/http://www.symmetrymagazine.org/article/november-2005/inventing-the-web](https://web.archive.org/web/20160324051401/http://www.symmetrymagazine.org/article/november-2005/inventing-the-web)

[16] "A short history of the Web," CERN. [Online]. Available: [https://home.cern/science/computing/the-birth-of-the-web/short-history-web/](https://home.cern/science/computing/the-birth-of-the-web/short-history-web/) (accessed Nov. 28, 2026).

[17] R. Dingledine, N. Mathewson, and P. Syverson, "Tor: The second-generation onion router," in _Proc. 13th USENIX Secur. Symp._, San Diego, CA, USA, 2004, pp. 303–320. [Online]. Available: [https://www.usenix.org/legacy/event/sec04/tech/dingledine.html](https://www.usenix.org/legacy/event/sec04/tech/dingledine.html)

[18] "Common Gateway Interface," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Common_Gateway_Interface](https://en.wikipedia.org/wiki/Common_Gateway_Interface) (accessed Nov. 28, 2026).

[19] J. J. Garrett, "Ajax: A new approach to web applications," Adaptive Path, Feb. 18, 2005. [Online]. Available: [https://web.archive.org/web/20150910072359/http://adaptivepath.org/ideas/ajax-new-approach-web-applications/](https://web.archive.org/web/20150910072359/http://adaptivepath.org/ideas/ajax-new-approach-web-applications/)

</div>
