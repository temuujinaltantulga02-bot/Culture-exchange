# Culture Exchange/Translator

A Java code forward program and tool that gives culturally appropriate answers to everyday awkward moments that create awful glares from surrounding 
people, whenever a Mongolian does a taboo within American culture and vice versa.  

## Overarching Problem

Students from smaller regions with distinct cultures have to adjust to American norms that most people here learned in childhood, so breaking one 
unknowingly can leave a bad impression. In Mongolia, for example, stepping on someone's foot can be read as a threat, so the usual way to make up for 
it is a handshake. That gesture isn't common in the States, and I've held out my hand and gotten nothing but air. Culture Translator lets a user 
describe their situation in simple words and get an appropriate answer, written by someone who understands the culture.

## Functions

1. The program will greet the user and ask for them to describe their issue.
2. After entering their issue, the program will create threads that will scan the sentence for 3 certain key words.
    - **Action** (a text file that has possible action words)
    - **Environment** (a text file that has possible environment words)
    - **Issue** (a text file that has possible issue words)
3. Once each thread is done with its job and all of them return true then the program will pull the predetermined answer from a combination of environment
and issue(the action can be looked over as it doesn't change much of the answer and complicates the code).
4. If all three do not return true or the combination doesn't match any within the predetermined answers. Then the program should return an error and ask
5. the user to "rephrase" the issue.

## System design
![System diagram](flowchart.drawio.png)


## Tech Stack

* Language: Java
* Library: Java standard library('java.io')
* Storage: Plain text files

## Setup
 
1. Install java and verify it with "java -version".
2. Clone the repo and enter the folder.
       git clone https://github.com/temuujinaltantulga02-bot/Culture-exchange.git
4. If you want to successfully run the program, run it within the folder as the code pulls from text files.

## Example Run

Program:
  > Welcome to the Culture Translator.
  > What issue are you facing? (type quit to kill the code)

User:
  > I am American attending a house warming event by a mongolian, what gifts should I bring?

Program:
  > You should consider bringing meat, candy, or yogurt. These items are common place as gifts in Mongolia.
  > What issue are you facing? (type quit to kill the code)

User:
  > quit

Program:
  > Goodbye. (program is killed)

## Schedule Feature
    Create a help feature to give a input sentence structure

## Roadmap
 
- [x] Greeting and the input loop
- [x] Gather the keyword text files (actions, environments, issues)
- [x] Write the Mongolia-specific responses
- [x] Tell the user exactly which part of their sentence failed
- [x] Schedule feature: `help` guide for phrasing and available issues
- [x] Add more issues and responses
- [x] Add American-to-Mongolian advice

## Demo

Video walkthrough: https://youtu.be/NeKQb0SOT3c?is=2oHwR-OHfU59jKE-
